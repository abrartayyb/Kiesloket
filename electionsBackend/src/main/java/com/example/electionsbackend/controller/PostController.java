package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;
import com.example.electionsbackend.dto.request.PostDto;
import org.springframework.ui.Model;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/api/posts")
@CrossOrigin(origins = "http://localhost:5173") // the vue dev server
public class PostController{

@Autowired
private IPostService service;

public PostController(IPostService service){
    this.service=service;
}


@PostMapping("/api/posts")
public Post create(@RequestBody PostDto dto){
    Post post = new Post();
    post.setTitle(dto.getTitle());
    post.setContent(dto.getContent());
    post.setPublishedBy(dto.getPublishedBy());
    return service.savePost(post);
}


@GetMapping("/")
public String showPostPage() {
    return "postPage";
}
@PostMapping("/save")
    public Post savePost(
            @ModelAttribute Post post,
            Model model
                         ){
    service.savePost(post);
    int id = service.savePost(post).getPostId();
    String message = "Record with id : '"+id+"' is saved successfully !";
    model.addAttribute("message", message);
    return post;
}

}
