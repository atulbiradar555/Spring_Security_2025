package com.exam.sec.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "_tasks")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int taskId;

	private int projectId;

	private String description;

	private LocalDate dueDate;

	private boolean completed;

	private int assignedToStudentId;

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public int getAssignedToStudentId() {
		return assignedToStudentId;
	}

	public void setAssignedToStudentId(int assignedToStudentId) {
		this.assignedToStudentId = assignedToStudentId;
	}

	public Task(int taskId, int projectId, String description, LocalDate dueDate, boolean completed,
			int assignedToStudentId) {
		this.taskId = taskId;
		this.projectId = projectId;
		this.description = description;
		this.dueDate = dueDate;
		this.completed = completed;
		this.assignedToStudentId = assignedToStudentId;
	}

	public Task() {
	}

	@Override
	public String toString() {
		return "Task [taskId=" + taskId + ", projectId=" + projectId + ", description=" + description + ", dueDate="
				+ dueDate + ", completed=" + completed + ", assignedToStudentId=" + assignedToStudentId + "]";
	}

}
