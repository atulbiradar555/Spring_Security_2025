package com.exam.sec.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.sec.model.ResearchProject;
import java.util.List;

@Repository
public interface ResearchProjectRepo extends JpaRepository<ResearchProject, Integer> {

	List<ResearchProject> findByIsArchived(boolean archived);
	
	List<ResearchProject> findByProfessorId(int professorId);

}
