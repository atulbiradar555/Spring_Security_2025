package com.exam.sec.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "comments")
public class Comment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int commentId;

	private int taskId;

	private int userId;

	private String commentText;

	private LocalDateTime timestamp;

	public int getCommentId() {
		return commentId;
	}

	public void setCommentId(int commentId) {
		this.commentId = commentId;
	}

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public Comment() {
	}

	public Comment(int commentId, int taskId, int userId, String commentText, LocalDateTime timestamp) {
		this.commentId = commentId;
		this.taskId = taskId;
		this.userId = userId;
		this.commentText = commentText;
		this.timestamp = timestamp;
	}

	@Override
	public String toString() {
		return "Comment [commentId=" + commentId + ", taskId=" + taskId + ", userId=" + userId + ", commentText="
				+ commentText + ", timestamp=" + timestamp + "]";
	}

}
