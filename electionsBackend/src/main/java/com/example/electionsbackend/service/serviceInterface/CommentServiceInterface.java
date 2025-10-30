package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;

import java.util.List;

public interface CommentServiceInterface {
    /**
     * @return succes status of the comment creation process
     */
    boolean createComment(Integer postId, NewCommentDto newCommentDto);

    /**
     * @param postId
     * @return List of comments with the requested postId
     */
    List<Comment> getCommentsByPostId(Integer postId);
}
