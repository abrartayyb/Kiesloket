package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;
import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceImplementation.PostServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api")
@CrossOrigin (
        origins = {
                "http://localhost:5173", "http://localhost:5174" },
allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS

        }
)
public class PostController{

@Autowired
private IPostService service;
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostServiceImpl postServiceImpl;
    @Autowired
    private IPostService iPostService;

    public PostController(IPostService service){
    this.service=service;
}


@PostMapping("/createPost")
public ResponseEntity<Post> create(@RequestBody PostDto dto){
    Post post = new Post();
    post.setTitle(dto.getTitle());
    post.setContent(dto.getContent());
    post.setPublishedBy(dto.getPublishedBy() == null || dto.getPublishedBy().equals("") ? null : dto.getPublishedBy().isBlank() ? "admin" : dto.getPublishedBy());
Post saved = postRepository.save(post);
return ResponseEntity.status(201).body(saved);
}

    @GetMapping("/GetAllPost")
    public List<Post> getAllPosts() {
        return postServiceImpl.getAllPosts();
    }

//@GetMapping("/")
//public String showPostPage() {
//    return "postPage";
//}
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
