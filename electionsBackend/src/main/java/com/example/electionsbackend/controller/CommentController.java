package com.example.electionsbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CommentController {
    @GetMapping("/getComments{$postId}")
    public ResponseEntity <?> getCommentsForPost(@PathVariable String postId){
        return
    }
}
