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
        if (meetsRequirements(postId)) {
            try {
                Comment comment = new Comment();
                comment.setPostId(postId);
                comment.setCommentContent(newCommentDto.getCommentContent());
                System.out.println("Assigned");
                commentRepository.save(comment);
                return true;
            } catch (Exception E) {
                System.out.println("E fuck up");
                return false;
            }
        }
        System.out.println("Req. fuck up");
        return false;
    }

    /**
     * Fetch all comments that have a certain post id
     */
    @Override
    public List<Comment> getCommentsByPostId(Integer postId) {
        System.out.println("Reached");
        if (postExists(postId)) {
            System.out.println("Post exists");
            return commentRepository.getCommentByPostId(postId);
        } else {
            System.out.println("Issue");
            return null;
        }
    }

    /**
     * Check if requirements are met when creating a comment.
     */
    private boolean meetsRequirements(Integer postId) {
        if (!postExists(postId)) {
            System.out.println("nice try, 404");
            return false;
        } else if (isCommentEmpty()) {
            System.out.println("nice try, yeet");
            return false;
        } else if (!aboveCharacterLimit()) {
            System.out.println("Nice try, too long");
            return false;
        }
        System.out.println("Requirements succeed");
        return true;
    }

    /**
     * Check if comment that has been received is empty
     */
    private boolean isCommentEmpty() {
        System.out.println("very much empty");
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
    private boolean aboveCharacterLimit() {
        System.out.println("300+ check");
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
