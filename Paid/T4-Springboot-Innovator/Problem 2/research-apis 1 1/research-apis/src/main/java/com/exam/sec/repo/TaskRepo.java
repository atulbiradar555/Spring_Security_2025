package com.exam.sec.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.sec.model.Task;
import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {

	List<Task> findByAssignedToStudentId(int assignedToStudentId);

	List<Task> findByProjectIdAndAssignedToStudentId(int projectId, int assignedToStudentId);

	List<Task> findByProjectId(int projectId);

}
