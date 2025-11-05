package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;

import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceImplementation.PostServiceImpl;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    private PostRepository postRepository;

    @Autowired
    private PostServiceImpl postServiceImpl;
    @Autowired
    private IPostService iPostService;

    private final SessionServiceInterface sessionServiceInterface;

    public PostController(IPostService service, SessionServiceInterface sessionServiceInterface) {
//    this.service =service;
        this.sessionServiceInterface = sessionServiceInterface;
    }


    @PostMapping("/createPost")
    public ResponseEntity<?> create(@RequestBody PostDto dto, @RequestHeader("Authorization") String token) {
        // Remove "Bearer " from token
        String jwtToken = token.replace("Bearer ", "");

        // Get username from session using session service
        String username = sessionServiceInterface.getUsernameFromSession(jwtToken);
        if (username == null) {
            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body("User not authenticated");
        }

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

//@PostMapping("/save")
//    public Post savePost(
//            @ModelAttribute Post post,
//            Model model
//                         ){
//    service.savePost(post);
//    int id = service.savePost(post).getPostId();
//    String message = "Record with id : '"+id+"' is saved successfully !";
//    model.addAttribute("message", message);
//    return post;
//}

}
