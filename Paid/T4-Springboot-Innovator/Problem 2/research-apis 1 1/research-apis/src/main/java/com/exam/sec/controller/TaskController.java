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

import com.exam.sec.dto.CommentRequest;
import com.exam.sec.model.Task;
import com.exam.sec.model.UserInfo;
import com.exam.sec.service.TaskService;

@RestController
public class TaskController {
	@Autowired
	TaskService taskService;

	@Autowired
	UserDetailsService userDetailsService;

	@PostMapping("/api/tasks")
	public ResponseEntity<?> assignTasks(@RequestBody Task task, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return taskService.assignTasks(task, user);
	}

	@PutMapping("/api/tasks/{taskId}/submit")
	public ResponseEntity<?> submitStudentTask(@PathVariable int taskId, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return taskService.submitStudentTask(taskId, user);
	}

	@PostMapping("/api/tasks/{taskId}/comments")
	public ResponseEntity<?> submitTaskComments(@PathVariable int taskId, Authentication authentication,
			@RequestBody CommentRequest commentReq) {
		UserInfo user = getUserFromAuthentication(authentication);
		return taskService.submitTaskComments(taskId, user, commentReq);
	}

	@GetMapping("/api/tasks/{taskId}/comments")
	public ResponseEntity<?> getTaskComments(@PathVariable int taskId, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return taskService.getTaskComments(taskId, user);
	}

	@GetMapping("/api/projects/{projectId}/tasks")
	public ResponseEntity<?> getProjectTasks(@PathVariable int projectId, Authentication authentication) {
		UserInfo user = getUserFromAuthentication(authentication);
		return taskService.getProjectTasks(projectId, user);
	}

	private UserInfo getUserFromAuthentication(Authentication authentication) {
		UserInfo user = (UserInfo) authentication.getPrincipal();
		user = (UserInfo) userDetailsService.loadUserByUsername(user.getUsername());
		return user;
	}

}
