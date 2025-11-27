package com.example.electionsbackend.service.implementation;

import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.model.User;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import com.example.electionsbackend.util.PaginationUtils;

@Service
public class CommentServiceImplementation implements CommentServiceInterface {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserServiceInterface userServiceInterface;

    public CommentServiceImplementation(CommentRepository commentRepository, PostRepository postRepository, UserServiceInterface userServiceInterface) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userServiceInterface = userServiceInterface;
    }

    /**
     * Create new comment
     */
    @Override
    public boolean createComment(Integer postId, NewCommentDto newCommentDto) {
        if (meetsRequirements(postId, newCommentDto)) {
            try {
                Comment comment = new Comment();

                // Set the post by fetching it from repository
                var existingPost = postRepository.getPostByPostId(postId);
                comment.setPost(existingPost);

                comment.setCommentContent(newCommentDto.getCommentContent());

                // Create and set user
                User user = new User();
                user.setUsername(newCommentDto.getUsername());
                comment.setUser(user);

                commentRepository.save(comment);
                return true;
            } catch (Exception E) {
                return false;
            }
        }
        return false;
    }

    /**
     * Changes the content of the comment to a deleted by admin message.
     */
    @Override
    public boolean deleteComment(Integer commentId, ExistingCommentDto existingCommentDto) {
        if (commentExists(commentId)) {

            try {
                Comment comment = commentRepository.findById(commentId).orElse(null);
                if (comment == null) return false;

                comment.setCommentContent(existingCommentDto.getCommentContent());

                commentRepository.save(comment);
                return true;
            } catch (Exception E) {
                return false;
            }
        }
        return false;
    }

    /**
     * Fetch all comments that have a certain post id -- Should return a list of comment DTOs
     */
    @Override
    public PagingResult<ExistingCommentDto> getCommentsByPostId(Integer postId, PaginationRequest paginationRequest) {
        if (postExists(postId)) {
            final Pageable pageable = PaginationUtils.getPageable(paginationRequest);
            final Page<Comment> comments = commentRepository.getCommentByPost_PostId(postId, pageable);
            // Map comment entities returned to the expected ExistingCommentDto
            final List<ExistingCommentDto> commentDtos = comments.stream()
                    .map(comment -> {
                        String username = comment.getUsername();
                        ExistingCommentDto dto = new ExistingCommentDto(
                                username,
                                comment.getCommentContent(),
                                new java.util.Date(comment.getPublishingDate().getTime()),
                                comment.getCommentId(),
                                username != null ? isAdmin(username) : false
                        );
                        return dto;
                    }).toList();
            return new PagingResult<>(
                    commentDtos,
                    comments.getTotalPages(),
                    comments.getTotalElements(),
                    comments.getSize(),
                    comments.getNumber(),
                    comments.isEmpty()
            );
        } else {
            return null;
        }
    }

    /**
     * Check if requirements are met when creating a comment.
     */
    private boolean meetsRequirements(Integer postId, NewCommentDto newCommentDto) {
        if (!postExists(postId)) {
            return false;
        } else if (isCommentEmpty(newCommentDto)) {
            return false;
        } else return !aboveCharacterLimit(newCommentDto);
    }

    /**
     * Check if comment that has been received is empty
     */
    private boolean isCommentEmpty(NewCommentDto newCommentDto) {
        return newCommentDto.getCommentContent() == null || newCommentDto.getCommentContent().trim().isEmpty();
    }

    /**
     * Check if post exists
     */
    private boolean postExists(Integer postId) {
        return postRepository.getPostByPostId(postId) != null;
    }

    /**
     * Check if comment exists
     */
    private boolean commentExists(Integer commentId) {
        return commentRepository.getCommentByCommentId(commentId) != null;
    }

    /**
     * Check if message is above the character limit for the database (max 300 characters)
     */
    private boolean aboveCharacterLimit(NewCommentDto newCommentDto) {
        int maxLength = 300;
        int messageLength = newCommentDto.getCommentContent().length();
        return (messageLength > maxLength);
    }

    /**
     * Check if comment has been made by a user with an Admin role / user type
     */
    private boolean isAdmin(String username) {
        return Objects.equals(this.userServiceInterface.checkUserRole(username), "admin");
    }
}
