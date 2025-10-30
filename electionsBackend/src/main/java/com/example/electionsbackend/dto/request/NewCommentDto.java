package com.example.electionsbackend.dto.request;

public class NewCommentDto {
    private String commentContent;

    // Required no-args constructor for JSON deserialization
    public NewCommentDto() {
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public String getCommentContent() {
        return commentContent;
    }

    @Override
    public String toString() {
        return "NewCommentDto{" +
                "commentContent='" + commentContent + '\'' +
                '}';
    }
}
