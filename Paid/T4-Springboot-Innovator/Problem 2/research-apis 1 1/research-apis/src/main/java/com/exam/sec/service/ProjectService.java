package com.exam.sec.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.sec.model.ResearchProject;
import com.exam.sec.model.Task;
import com.exam.sec.model.UserInfo;
import com.exam.sec.repo.ResearchProjectRepo;
import com.exam.sec.repo.TaskRepo;

@Service
public class ProjectService {

	@Autowired
	ResearchProjectRepo researchProjectRepo;

	@Autowired
	TaskRepo taskRepo;

	public ResponseEntity<?> getNonArchivedProjects() {
		List<ResearchProject> nonArchivedProjects = researchProjectRepo.findByIsArchived(false);
		return ResponseEntity.ok(nonArchivedProjects);
	}

	public ResponseEntity<?> getOwnProjects(UserInfo user) {
		switch (user.getRole()) {
		case "STUDENT": {
			List<ResearchProject> studentProjects = new ArrayList<>();
			List<Task> userTasks = taskRepo.findByAssignedToStudentId(user.getId());
			Set<Integer> uniqueProjectIds = userTasks.stream().map(Task::getProjectId).collect(Collectors.toSet());
			for (Integer id : uniqueProjectIds) {
				Optional<ResearchProject> researchProject = researchProjectRepo.findById(id);
				studentProjects.add(researchProject.get());
			}
			return ResponseEntity.ok(studentProjects);
		}
		case "PROFESSOR": {
			List<ResearchProject> professorProjects = researchProjectRepo.findByProfessorId(user.getId());
			return ResponseEntity.ok(professorProjects);
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + user.getRole());
		}
	}

	public ResponseEntity<?> createProject(ResearchProject project, UserInfo user) {
		project.setProfessorId(user.getId());
		project.setArchived(false);
		ResearchProject savedProject = researchProjectRepo.save(project);
		return ResponseEntity.status(201).body(savedProject);
	}

	public ResponseEntity<?> archiveProject(int projectId, UserInfo user) {
		Map<String, String> resp = new HashMap<>();
		Optional<ResearchProject> projectOptn = researchProjectRepo.findById(projectId);
		if (projectOptn.isEmpty()) {
			resp.put("error", "Project not found.");
			return ResponseEntity.status(404).body(resp);
		}
		ResearchProject project = projectOptn.get();
		if (project.getProfessorId() != user.getId()) {
			resp.put("error", "You are not authorized to archive this project.");
			return ResponseEntity.status(403).body(resp);
		}
		project.setArchived(true);
		researchProjectRepo.save(project);
		resp.put("message", "Project archived successfully.");
		return ResponseEntity.status(200).body(resp);
	}

}
