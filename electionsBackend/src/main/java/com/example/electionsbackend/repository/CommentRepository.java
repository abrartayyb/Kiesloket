package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.Comment;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    List<Comment> getCommentByPostId(Integer postId);

    List<Comment> getCommentByPostIdOrderByPublishingDateAsc(Integer postId);
}
