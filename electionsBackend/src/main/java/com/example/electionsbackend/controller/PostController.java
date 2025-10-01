package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;
import org.springframework.ui.Model;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping ("/Post")
public class PostController{

@Autowired
private IPostService service;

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
