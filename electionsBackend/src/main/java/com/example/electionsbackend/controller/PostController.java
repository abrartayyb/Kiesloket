package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;
import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.repository.PostRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
/**
* Creates a REST controller under /api.
* POST /api/createPost reads a PostDto, builds a Post, and saves it with PostRepository.
* Returns the saved Post with HTTP 201 -> Created.
* @author: Abrar
*/
@RestController
@RequestMapping ("/api")
public class PostController{


    @Autowired
    private PostRepository postRepository;

@PostMapping("/createPost")
public ResponseEntity<Post> create(@RequestBody PostDto dto){
    Post post = new Post();
    post.setTitle(dto.getTitle());
    post.setContent(dto.getContent());
    post.setPublishedBy(dto.getPublishedBy());
Post saved = postRepository.save(post);
return ResponseEntity.status(201).body(saved);
}


}
