package com.example.electionsbackend.controller;

import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import com.example.electionsbackend.config.ExceptionMessages;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api")
public class CommentController {
    private ExceptionMessages exceptionMessages;
    private CommentServiceInterface commentServiceInterface;
    private SessionServiceInterface sessionServiceInterface;

    /**
     * Should return a list of comment entities that have been places on the post with the Id from the request url (and status code 200)
     * Else it should return the propper exception message. (500 if something went wrong server side, 400 if bad request)
     *
     * @param postId
     * @return Response Entity with propper status code and message
     */
    @GetMapping("/getComments{$postId}")
    public ResponseEntity<?> getCommentsForPost(@PathVariable int postId) {
        try {
            // Return list of comments
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body("great success");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body("something fucked up");
        }
    }

    /**
     * Should create the users comment in the database.
     * @param postId
     * @return
     */
    @PostMapping("/createComment{$postId}")
    public ResponseEntity<?> addCommentToPost(@PathVariable int postId, @RequestHeader String jwToken) {
        try {
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body("great success");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body("something fucked up");
        }
    }
}
