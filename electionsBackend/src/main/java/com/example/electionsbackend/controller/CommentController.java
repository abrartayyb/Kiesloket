package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import com.example.electionsbackend.config.ExceptionMessages;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api")
public class CommentController {
    private ExceptionMessages exceptionMessages;
    private final CommentServiceInterface commentServiceInterface;
    private SessionServiceInterface sessionServiceInterface;
    private ExistingCommentDto existingCommentDto;

    public CommentController(CommentServiceInterface commentServiceInterface) {
        this.commentServiceInterface = commentServiceInterface;
    }

    /**
     * Should return a list of comment entities that have been places on the post with the Id from the request url (and status code 200)
     * Else it should return the propper exception message. (500 if something went wrong server side, 400 if bad request)
     *
     * @param postId
     * @return Response Entity with propper status code and message
     */
    @GetMapping("/comments/{postId}")
    public ResponseEntity<?> getCommentsForPost(@PathVariable Integer postId) {
        try {
            System.out.println("yes");
            System.out.println(postId);
            List<Comment> commentList = commentServiceInterface.getCommentsByPostId(postId);
            System.out.println("Yes");
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(commentList);
        } catch (Exception e) {
            System.out.println("No");
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body("something fucked up");
        }
    }

    /**
     * Should create the users comment in the database.
     *
     * @param postId
     * @return succes and post (eventually)
     */
    @PostMapping("/addComment/{postId}")
    public ResponseEntity<?> addCommentToPost(@PathVariable Integer postId, @RequestBody NewCommentDto newCommentDto) {
        try {
            System.out.println(newCommentDto);
            commentServiceInterface.createComment(postId, newCommentDto);
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body("great success");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body("something fucked up");
        }
    }
}
