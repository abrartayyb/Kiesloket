package com.example.electionsbackend.dto.request;

import java.sql.Timestamp;

/**
 *DTO for creating a post.
 *It holds title, content, and publishedBy values.
 * Includes empty+full constructors and getters/setters for JSON binding in Spring.
 *
 * @author: Abrar
 */

public class PostDto {
    private String title;
    private String content;
    private String publishedBy;
    private Timestamp publishedOn;

    public PostDto(String title, String content,  String publishedBy, Timestamp publishedOn) {
        this.title = title;
        this.content = content;
        this.publishedBy = publishedBy;
        this.publishedOn = publishedOn;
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

    public Timestamp getPublishedAt() { return  publishedOn; }
    public void setPublishedAt(Timestamp publishedOn) { this.publishedOn = publishedOn; }

}
