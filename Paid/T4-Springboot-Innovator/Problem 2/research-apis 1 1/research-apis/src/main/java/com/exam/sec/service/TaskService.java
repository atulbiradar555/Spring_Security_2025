package com.exam.sec.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.sec.dto.CommentRequest;
import com.exam.sec.model.Comment;
import com.exam.sec.model.ResearchProject;
import com.exam.sec.model.Task;
import com.exam.sec.model.UserInfo;
import com.exam.sec.repo.CommentRepo;
import com.exam.sec.repo.ResearchProjectRepo;
import com.exam.sec.repo.TaskRepo;

@Service
public class TaskService {

	@Autowired
	CommentRepo commentRepo;

	@Autowired
	ResearchProjectRepo researchProjectRepo;

	@Autowired
	TaskRepo taskRepo;

	public ResponseEntity<?> assignTasks(Task task, UserInfo user) {
		Map<String, Object> resp = new HashMap<>();
		int projectId = task.getProjectId();
		Optional<ResearchProject> projectOptn = researchProjectRepo.findById(projectId);
		if (projectOptn.isEmpty()) {
			resp.put("error", "Project not found.");
			return ResponseEntity.status(404).body(resp);
		}
		ResearchProject project = projectOptn.get();
		if (project.getProfessorId() != user.getId()) {
			resp.put("error", "You can only assign tasks in your own projects.");
			return ResponseEntity.status(403).body(resp);
		}
		task.setCompleted(false);
		Task savedTask = taskRepo.save(task);
		resp.put("taskId", savedTask.getTaskId());
		resp.put("message", "Task assigned to student.");
		return ResponseEntity.status(201).body(resp);
	}

	public ResponseEntity<?> submitStudentTask(int taskId, UserInfo user) {
		Map<String, Object> resp = new HashMap<>();
		Optional<Task> taskOptn = taskRepo.findById(taskId);
		if (taskOptn.isEmpty()) {
			resp.put("error", "Task not found.");
			return ResponseEntity.status(404).body(resp);
		}
		Task task = taskOptn.get();
		if (task.getAssignedToStudentId() != user.getId()) {
			resp.put("error", "You are not assigned to this task.");
			return ResponseEntity.status(403).body(resp);
		}
		task.setCompleted(true);
		taskRepo.save(task);
		resp.put("message", "Task marked as completed.");
		return ResponseEntity.ok(resp);
	}

	public ResponseEntity<?> submitTaskComments(int taskId, UserInfo user, CommentRequest commentReq) {
		Map<String, Object> resp = new HashMap<>();
		Optional<Task> taskOptn = taskRepo.findById(taskId);
		if (taskOptn.isEmpty()) {
			resp.put("error", "Task not found.");
			return ResponseEntity.status(404).body(resp);
		}
		Task task = taskOptn.get();
		switch (user.getRole()) {
		case "STUDENT": {
			// Check if he was assigned to this task
			if (task.getAssignedToStudentId() != user.getId()) {
				resp.put("error", "You cannot comment on this task.");
				return ResponseEntity.status(403).body(resp);
			}
			Comment comment = new Comment();
			comment.setCommentText(commentReq.getCommentText());
			comment.setTaskId(taskId);
			comment.setTimestamp(LocalDateTime.now());
			comment.setUserId(user.getId());
			Comment savedComment = commentRepo.save(comment);
			resp.put("commentId", savedComment.getCommentId());
			resp.put("message", "Comment added,");
			return ResponseEntity.ok(resp);
		}
		case "PROFESSOR": {
			int projectId = task.getProjectId();
			Optional<ResearchProject> projectOptn = researchProjectRepo.findById(projectId);
			if (projectOptn.isEmpty()) {
				resp.put("error", "Project not found.");
				return ResponseEntity.status(404).body(resp);
			}
			ResearchProject project = projectOptn.get();
			if (project.getProfessorId() != user.getId()) {
				resp.put("error", "You cannot comment on this task.");
				return ResponseEntity.status(403).body(resp);
			}
			Comment comment = new Comment();
			comment.setCommentText(commentReq.getCommentText());
			comment.setTaskId(taskId);
			comment.setTimestamp(LocalDateTime.now());
			comment.setUserId(user.getId());
			Comment savedComment = commentRepo.save(comment);
			resp.put("commentId", savedComment.getCommentId());
			resp.put("message", "Comment added,");
			return ResponseEntity.ok(resp);
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + user.getRole());
		}
	}

	public ResponseEntity<?> getTaskComments(int taskId, UserInfo user) {
		List<Comment> comments = commentRepo.findByTaskIdAndUserId(taskId, user.getId());
		if (comments.isEmpty()) {
			Map<String, String> resp = new HashMap<>();
			resp.put("error", "You are not authorized to view comments for this task.");
			return ResponseEntity.status(403).body(resp);
		}
		return ResponseEntity.status(200).body(comments);
	}

	public ResponseEntity<?> getProjectTasks(int projectId, UserInfo user) {
		List<Task> finalTasks = new ArrayList<>();
		switch (user.getRole()) {
		case "STUDENT": {
			List<Task> tasks = taskRepo.findByProjectIdAndAssignedToStudentId(projectId, user.getId());
			finalTasks.addAll(tasks);
			break;
		}
		case "PROFESSOR": {
			Optional<ResearchProject> projectOptn = researchProjectRepo.findById(projectId);
			if (projectOptn.isEmpty()) {
				return ResponseEntity.status(404).body("Project not found.");
			}
			ResearchProject project = projectOptn.get();
			if (project.getProfessorId() != user.getId()) {
				return ResponseEntity.status(403).body("You can only view assigned project tasks.");
			}
			List<Task> tasks = taskRepo.findByProjectId(projectId);
			finalTasks.addAll(tasks);
			break;
		}
		}
		return ResponseEntity.status(200).body(finalTasks);
	}

}
