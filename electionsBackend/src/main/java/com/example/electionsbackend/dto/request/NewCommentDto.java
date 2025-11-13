package com.example.electionsbackend.dto.request;

import com.example.electionsbackend.model.User;

public class NewCommentDto {
    private String commentContent;
    private String username;

    // Required no-args constructor for JSON deserialization
    public NewCommentDto() {
    }

    public void setCommentContent(String commentContent, String username) {
        this.commentContent = commentContent;
        this.username = username;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }
}
