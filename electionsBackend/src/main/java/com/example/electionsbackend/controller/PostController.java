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
    @Autowired
    private AuthenticationUtils authenticationUtils;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostServiceImpl postServiceImpl;
    @Autowired
    private IPostService iPostService;


    public PostController(IPostService service) {
    }


    @PostMapping("/createPost")
    public ResponseEntity<?> create(@RequestBody PostDto dto, @RequestHeader("Authorization") String token) {
        // Authenticate user using utility
        AuthenticationUtils.AuthenticationResult authResult = authenticationUtils.authenticateUser(token);
        if (!authResult.isAuthenticated()) {
            return authResult.getErrorResponse();
        }

        String username = authResult.getUsername();

        Post post = new Post();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setPublishedBy(username);
        Post saved = postRepository.save(post);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/GetAllPost")
    public List<Post> getAllPosts() {
        return postServiceImpl.getAllPosts();
    }

    @GetMapping("/showPostPage/{postId}")
    public ResponseEntity<PostDto> showPostPage(@PathVariable String postId) {
        PostDto post = iPostService.getPostById(Integer.parseInt(postId));
        if (post != null) {
            return ResponseEntity.ok(post);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
