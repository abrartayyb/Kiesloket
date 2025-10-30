package com.example.electionsbackend.dto.request;

import java.util.Date;

public class NewCommentDto {
    private String commentContent;

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public String getCommentContent() {
        return commentContent;
    }
}
