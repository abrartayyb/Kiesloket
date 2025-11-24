package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.NewCommentDto;
import com.example.electionsbackend.dto.response.ExistingCommentDto;
import com.example.electionsbackend.model.Comment;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;

import java.awt.print.Pageable;
import java.util.List;

public interface CommentServiceInterface {
    /**
     * @return succes status of the comment creation process
     */
    boolean createComment(Integer postId, NewCommentDto newCommentDto);

    /**
     * @ return status of the deleting a comment
     */
    boolean deleteComment(Integer commentId, ExistingCommentDto existingCommentDto);

    /**
     * @param
     * @return List of comments with the requested postId
     */
    PagingResult<ExistingCommentDto> getCommentsByPostId(Integer postId, PaginationRequest paginationRequest);


}

