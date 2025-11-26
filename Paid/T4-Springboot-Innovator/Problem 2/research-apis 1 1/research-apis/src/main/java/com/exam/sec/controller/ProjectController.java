package com.exam.sec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exam.sec.model.ResearchProject;
import com.exam.sec.model.UserInfo;
import com.exam.sec.service.ProjectService;

@RestController
public class ProjectController {

	@Autowired
	ProjectService projectService;

	@Autowired
	UserDetailsService userDetailsService;

	@GetMapping("/api/projects")
	public ResponseEntity<?> getNonArchivedProjects() {
		return projectService.getNonArchivedProjects();
	}

	@GetMapping("/api/projects/my")
	public ResponseEntity<?> getOwnProjects(Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return projectService.getOwnProjects(user);
	}

	@PostMapping("/api/projects")
	public ResponseEntity<?> createProject(@RequestBody ResearchProject project, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return projectService.createProject(project, user);
	}

	@PutMapping("/api/projects/{projectId}/archive")
	public ResponseEntity<?> archiveProject(@PathVariable int projectId, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return projectService.archiveProject(projectId, user);
	}

	private UserInfo getUserFromAuthentication(Authentication authentication) {
		UserInfo user = (UserInfo) authentication.getPrincipal();
		user = (UserInfo) userDetailsService.loadUserByUsername(user.getUsername());
		return user;
	}

}
