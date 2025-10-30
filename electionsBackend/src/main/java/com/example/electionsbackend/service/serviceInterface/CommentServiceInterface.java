package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.Comment;

import java.util.List;

public interface CommentServiceInterface {
    /**
     * @return succes status of the comment creation process
     */
    boolean createComment(int postId);

    /**
     *
     * @param postId
     * @return List of comments with the requested postId
     */
    List getCommentsByPostId(int postId);
}
