package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.repository.CommentRepository;
import com.example.electionsbackend.service.serviceInterface.CommentServiceInterface;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import com.example.electionsbackend.service.serviceInterface.SessionServiceInterface;
import com.example.electionsbackend.service.serviceInterface.UserServiceInterface;

import java.util.List;

import java.util.Objects;

public class CommentServiceImplementation implements CommentServiceInterface {
    private UserServiceInterface userServiceInterface;
    private IPostService iPostService;
    private SessionServiceInterface sessionServiceInterface;
    private NewCommentDto newCommentDto;
    private ExistingCommentDto existingCommentDto;
    private CommentRepository commentRepository;

    /**
     * Create new comment
     */
    public boolean createComment(int postId) {
        if (meetsRequirements()) {
            try {
                Comment comment = new Comment();
                comment.setPostId(newCommentDto.getPostId());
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
    public List getCommentsByPostId(int postId) {
        return commentRepository.getCommentByPostId(postId);
    }

    /**
     * Check if requirements are met when creating a comment.
     */
    private boolean meetsRequirements() {
        if (!postExists()) {
            return false;
        } else if (isCommentEmpty()) {
            return false;
        } else return !aboveCharacterLimit();

    }

    /**
     * Check if comment that has been received is empty
     */
    private boolean isCommentEmpty() {
        return newCommentDto.getCommentContent() == null || newCommentDto.getCommentContent().trim().isEmpty();
    }

    /**
     * Check if post exists
     */
    private boolean postExists() {
        return iPostService.getPostById(newCommentDto.getPostId()) != null;
    }

    /**
     * Check if message is above the character limit for the database (max 300 characters)
     */
    private boolean aboveCharacterLimit() {
        int maxLength = 300;
        int messageLength = newCommentDto.getCommentContent().length();
        return !(messageLength < maxLength);
    }

    /**
     * Check if comment has been made by a user with an Admin role / user type
     */
    private boolean isAdmin() {
        return Objects.equals(this.userServiceInterface.checkUserRole(existingCommentDto.getCommentContent()), "Admin");
    }
}
