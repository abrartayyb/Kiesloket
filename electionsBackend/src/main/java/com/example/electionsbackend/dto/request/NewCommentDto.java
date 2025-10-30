package com.example.electionsbackend.dto.request;

import java.util.Date;

public class NewCommentDto {
    private Integer postId;
    private String commentContent;
    private Date publishingDate;

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public void setPublishingDate(Date publishingDate) {
        this.publishingDate = publishingDate;
    }

    public Date getPublishingDate() {
        return publishingDate;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public Integer getPostId() {
        return postId;
    }
}
