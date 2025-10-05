package com.example.electionsbackend.dto.request;

public class PostDto {
    private String title;
    private String content;
    private String publishedBy;

    public PostDto(String title, String content,  String publishedBy) {
        this.title = title;
        this.content = content;
        this.publishedBy = publishedBy;
    }

    public PostDto() {

    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getPublishedBy() {
        return publishedBy;
    }
    public void setPublishedBy(String publishedBy) {
        this.publishedBy = publishedBy;
    }

}
