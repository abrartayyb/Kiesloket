package com.example.electionsbackend.dto.response;

import java.util.Date;

public class ExistingCommentDto {
    private String username;
    private String commentContent;
    private Date publishingDate;
    private Integer commentId;
    private boolean isAdminComment;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public void setPublishingDate(Date publishingDate) {
        this.publishingDate = publishingDate;
    }

    public void setIsAdminComment(boolean isAdminComment) {
        this.isAdminComment = isAdminComment;
    }

    public String getUsername() {
        return username;
    }

    public Integer getCommentId() {
        return commentId;
    }

    public Date getPublishingDate() {
        return publishingDate;
    }

    public String getCommentContent() {
        return commentContent;
    }

    private boolean getIsAdminComment() {
        return isAdminComment;
    }
}
