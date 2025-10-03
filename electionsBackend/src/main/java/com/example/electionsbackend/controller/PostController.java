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

@RestController
@RequestMapping ("/api")
public class PostController{

@Autowired
private IPostService service;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private IPostService iPostService;

    public PostController(IPostService service){
    this.service=service;
}


@PostMapping("/createPost")
public ResponseEntity<?> create(@RequestBody PostDto dto){
    if (!iPostService.savePost(dto)) {
        return ResponseEntity.badRequest().body("Post could not be found");

    } else if (iPostService.savePost(dto)){
        return ResponseEntity.ok().body("post is saved!");
    }
    return ResponseEntity.status(HttpStatus.valueOf(500)).body("Error!");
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
