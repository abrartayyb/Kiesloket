package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Integer> {
    Post getPostByPostId(Integer postId);
}