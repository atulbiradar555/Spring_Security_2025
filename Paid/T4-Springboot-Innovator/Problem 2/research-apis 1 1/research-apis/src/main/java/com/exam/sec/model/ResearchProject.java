package com.exam.sec.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ResearchProject {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int projectId;

	private String title;

	private String fieldOfStudy;

	private LocalDate startDate;

	private LocalDate endDate;

	private int professorId;

	private boolean isArchived;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFieldOfStudy() {
		return fieldOfStudy;
	}

	public void setFieldOfStudy(String fieldOfStudy) {
		this.fieldOfStudy = fieldOfStudy;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public int getProfessorId() {
		return professorId;
	}

	public void setProfessorId(int professorId) {
		this.professorId = professorId;
	}

	public boolean isArchived() {
		return isArchived;
	}

	public void setArchived(boolean isArchived) {
		this.isArchived = isArchived;
	}

	public ResearchProject() {
	}

	public ResearchProject(int projectId, String title, String fieldOfStudy, LocalDate startDate, LocalDate endDate,
			int professorId, boolean isArchived) {
		this.projectId = projectId;
		this.title = title;
		this.fieldOfStudy = fieldOfStudy;
		this.startDate = startDate;
		this.endDate = endDate;
		this.professorId = professorId;
		this.isArchived = isArchived;
	}

	@Override
	public String toString() {
		return "ResearchProject [projectId=" + projectId + ", title=" + title + ", fieldOfStudy=" + fieldOfStudy
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", professorId=" + professorId + ", isArchived="
				+ isArchived + "]";
	}

}
