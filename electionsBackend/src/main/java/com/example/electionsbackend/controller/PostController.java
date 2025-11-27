package com.example.electionsbackend.controller;

import java.util.List;

import com.example.electionsbackend.util.AuthenticationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceImplementation.PostServiceImpl;
import com.example.electionsbackend.service.serviceInterface.IPostService;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Creates a REST controller under /api.
 * POST /api/createPost reads a PostDto, builds a Post, and saves it with PostRepository.
 * GET /api/GetAllPost returns a list of all the posts.
 * GET /api/{postId} returns all the contents of the posts.
 * Returns the saved Post with HTTP 201 -> Created.
 *
 * @author: Abrar & Michel Bos
 */
@RestController
@RequestMapping("/api")
public class PostController {

    private final AuthenticationUtils authenticationUtils;
    private final PostRepository postRepository;
    private final IPostService postService;

    @Autowired
    public PostController(AuthenticationUtils authenticationUtils,
                          PostRepository postRepository,
                          IPostService postService) {
        this.authenticationUtils = authenticationUtils;
        this.postRepository = postRepository;
        this.postService = postService;
    }

    @PostMapping("/createPost")
    public ResponseEntity<?> create(@RequestBody PostDto dto, @RequestHeader("Authorization") String token) {

        AuthenticationUtils.AuthenticationResult authResult = authenticationUtils.authenticateUser(token);
        if (!authResult.isAuthenticated()) {
            return authResult.getErrorResponse();
        }

        Post post = new Post();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setPublishedBy(authResult.getUsername());

        Post saved = postRepository.save(post);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/GetAllPost")
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/showPostPage/{postId}")
    public ResponseEntity<PostDto> showPostPage(@PathVariable String postId) {
        PostDto post = postService.getPostById(Integer.parseInt(postId));
        if (post != null) {
            return ResponseEntity.ok(post);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
