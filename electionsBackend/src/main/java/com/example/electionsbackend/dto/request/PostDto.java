package com.example.electionsbackend.dto.request;

/**
 * DTO for creating a post.
 * It holds title, content, and publishedBy values.
 * Includes empty+full constructors and getters/setters for JSON binding in Spring.
 *
 * @author: Abrar
 */

public class PostDto {
    private String title;
    private String content;
    private String publishedBy;

    public PostDto(String title, String content, String publishedBy) {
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
