package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.Objects;

@Service
public class CommentServiceImplementation implements CommentServiceInterface {
    private UserServiceInterface userServiceInterface;
    private IPostService iPostService;
    private SessionServiceInterface sessionServiceInterface;
    private NewCommentDto newCommentDto;
    private ExistingCommentDto existingCommentDto;
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentServiceImplementation(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    /**
     * Create new comment
     */
    @Override
    public boolean createComment(Integer postId, NewCommentDto newCommentDto) {
        if (meetsRequirements(postId, newCommentDto)) {
            try {
                Comment comment = new Comment();
                comment.setPostId(postId);
                comment.setCommentContent(newCommentDto.getCommentContent());
                commentRepository.save(comment);
                return true;
            } catch (Exception E) {
                return false;
            }
        }
        return false;
    }

    /**
     * Fetch all comments that have a certain post id
     */
    @Override
    public List<Comment> getCommentsByPostId(Integer postId) {
        if (postExists(postId)) {
            return commentRepository.getCommentByPostIdOrderByPublishingDateAsc(postId);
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
        } else if (aboveCharacterLimit(newCommentDto)) {
            return false;
        }
        return true;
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
    private boolean isAdmin() {
        return Objects.equals(this.userServiceInterface.checkUserRole(existingCommentDto.getCommentContent()), "Admin");
    }
}
