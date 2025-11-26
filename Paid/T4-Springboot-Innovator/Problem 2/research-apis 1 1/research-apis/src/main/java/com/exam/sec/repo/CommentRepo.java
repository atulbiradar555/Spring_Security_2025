package com.exam.sec.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.sec.model.Comment;
import java.util.List;

@Repository
public interface CommentRepo extends JpaRepository<Comment, Integer> {

	List<Comment> findByTaskIdAndUserId(int taskId, int userId);
}
