package com.example.electionsbackend.controller;

import com.example.electionsbackend.util.AuthenticationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;

@Controller
@RequestMapping("/api")
public class CommentController {
    private final CommentServiceInterface commentServiceInterface;

    @Autowired
    private AuthenticationUtils authenticationUtils;

    public CommentController(CommentServiceInterface commentServiceInterface) {
        this.commentServiceInterface = commentServiceInterface;
    }

    private boolean isValidSortField(String field) {
        // Add all valid field names from Comment entity
        return field != null && (
                field.equals("commentId") ||
                        field.equals("post") ||
                        field.equals("user") ||
                        field.equals("commentContent") ||
                        field.equals("publishingDate")
        );
    }

    /**
     * Should return a list of comment entities that have been places on the post
     * with the id from the request url (and status code 200)
     * Else it should return the propper exception message. (500 if something went
     * wrong server side, 400 if bad request)
     * <p>
     * Structuring of this has mostly been based on these sources:
     * - https://www.baeldung.com/spring-data-jpa-pagination-sorting
     * - https://ardijorganxhi.medium.com/implement-pagination-at-your-spring-boot-application-a540270b5f60
     *
     * @param postId - post to fetch comments for
     * @return Response Entity with propper status code and message
     */
    @GetMapping("/comments/{postId}")
    public ResponseEntity<?> getCommentsForPost(@PathVariable Integer postId,
                                                @RequestParam(required = false) Integer page,
                                                @RequestParam(required = false) Integer size,
                                                @RequestParam(required = false) String sortField,
                                                @RequestParam(required = false) Sort.Direction direction) {
        try {
            // Create and validate pagination request
            final PaginationRequest paginationRequest = new PaginationRequest();

            // Set and validate page number
            int pageNum = (page != null && page >= 0) ? page : 0;
            paginationRequest.setPage(pageNum);

            // Set and validate page size
            int pageSize = (size != null && size > 0) ? size : 10;
            paginationRequest.setSize(pageSize);

            // Set and validate sort field (must match entity field names)
            String validSortField = (sortField != null && !sortField.trim().isEmpty()) ? sortField : "commentId";
            // Validate the sort field is a valid field name from the Comment entity
            if (!isValidSortField(validSortField)) {
                validSortField = "commentId"; // fallback to default if invalid
            }
            paginationRequest.setSortField(validSortField);

            // Set and validate sort direction
            Sort.Direction sortDir = (direction != null) ? direction : Sort.Direction.DESC;
            paginationRequest.setDirection(sortDir);

            final PagingResult<ExistingCommentDto> commentList = commentServiceInterface.getCommentsByPostId(postId,
                    paginationRequest);

            if (commentList == null) {
                return ResponseEntity.status(HttpStatusCode.valueOf(404)).body("No comments found");
            }

            return ResponseEntity.ok(commentList);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching comments: " + e.getMessage());
        }
    }

    /**
     * Should create the users comment in the database.
     *
     * @return succes and post (eventually)
     */
    @PostMapping("/addComment/{postId}")
    public ResponseEntity<?> addCommentToPost(@PathVariable Integer postId,
                                              @RequestBody NewCommentDto newCommentDto,
                                              @RequestHeader("Authorization") String token) {
        try {
            // Authenticate user using utility
            AuthenticationUtils.AuthenticationResult authResult = authenticationUtils.authenticateUser(token);
            if (!authResult.isAuthenticated()) {
                return authResult.getErrorResponse();
            }

            String username = authResult.getUsername();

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

    /**
     * Changes the comment content to a deleted by admin message
     *
     * @param commentId to fetch comment
     * @param token requires authorization token
     * @return success and content change
     */
    @PostMapping("/deleteComment/{commentId}")
    public ResponseEntity<?> deleteCommentFromPost(@PathVariable Integer commentId,
                                                   @RequestBody ExistingCommentDto existingCommentDto,
                                                   @RequestHeader ("Authorization")  String token) {
        try {
            // Authenticate user using utility
            AuthenticationUtils.AuthenticationResult authResult = authenticationUtils.authenticateUser(token);
            if (!authResult.isAuthenticated()) {
                return authResult.getErrorResponse();

            }

            if (commentServiceInterface.deleteComment(commentId, existingCommentDto)) {
                return ResponseEntity.status(HttpStatusCode.valueOf(200))
                        .body("Comment deleted successfully");
            } else {
                return ResponseEntity.status(HttpStatusCode.valueOf(400))
                        .body("Bad request.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error deleting comment: " + e.getMessage());
        }
    }
}