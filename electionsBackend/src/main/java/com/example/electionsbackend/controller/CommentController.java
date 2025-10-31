package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api")
public class CommentController {
    private final CommentServiceInterface commentServiceInterface;
    private final SessionServiceInterface sessionServiceInterface;

    public CommentController(CommentServiceInterface commentServiceInterface, SessionServiceInterface sessionServiceInterface) {
        this.commentServiceInterface = commentServiceInterface;
        this.sessionServiceInterface = sessionServiceInterface;

    }

    /**
     * Should return a list of comment entities that have been places on the post with the id from the request url (and status code 200)
     * Else it should return the propper exception message. (500 if something went wrong server side, 400 if bad request)
     *
     * @param postId - post to fetch comments for
     * @return Response Entity with propper status code and message
     */
    @GetMapping("/comments/{postId}")
    public ResponseEntity<?> getCommentsForPost(@PathVariable Integer postId, @RequestParam(required = false) Integer page,
                                                @RequestParam(required = false) Integer size,
                                                @RequestParam(required = false) String sortField,
                                                @RequestParam(required = false) Sort.Direction direction) {
        try {
            final PaginationRequest paginationRequest = new PaginationRequest(page, size, sortField, direction);
            final PagingResult<ExistingCommentDto> commentList = commentServiceInterface.getCommentsByPostId(postId, paginationRequest);
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(commentList);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500)).body("something fucked up");
        }
    }

    /**
     * Should create the users comment in the database.
     *
     * @param postId - post to comment on
     * @return succes and post (eventually)
     */
    @PostMapping("/addComment/{postId}")
    public ResponseEntity<?> addCommentToPost(@PathVariable Integer postId,
                                              @RequestBody NewCommentDto newCommentDto,
                                              @RequestHeader("Authorization") String token) {
        try {
            // Remove "Bearer " from token
            String jwtToken = token.replace("Bearer ", "");

            // Get username from session using session service
            String username = sessionServiceInterface.getUsernameFromSession(jwtToken);
            if (username == null) {
                return ResponseEntity.status(HttpStatusCode.valueOf(401))
                        .body("User not authenticated");
            }

            // Set username in DTO to use in comment service
            newCommentDto.setUsername(username);

            if (commentServiceInterface.createComment(postId, newCommentDto)) {
                return ResponseEntity.status(HttpStatusCode.valueOf(200))
                        .body("Comment added successfully");
            } else {
                return ResponseEntity.status(HttpStatusCode.valueOf(400))
                        .body("Bad request.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error creating comment: " + e.getMessage());
        }
    }
}
