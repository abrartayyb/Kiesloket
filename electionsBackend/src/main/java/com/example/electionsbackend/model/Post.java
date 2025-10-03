package com.example.electionsbackend.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    @Column(name = "idpost", nullable = false, unique = true)
    private int postId;

    @Column (name = "title", nullable = false, length = 60)
    private String title;

    @Column ( name = "content", nullable = false, length = 120)
    private String content;

    @Column (name = "publishing_date", nullable = false)
    private LocalDateTime publishingDate;

    @Column (name ="published_by", nullable = false, length = 45)
    private String publishedBy;

    @PrePersist
    void onCreate() {
        if (publishingDate == null) {
            publishingDate = java.time.LocalDateTime.now();
        }
    }

    public Post(int postId, String title, String content, LocalDateTime publishingDate, String publishedBy) {
    this.postId = postId;
    this.title = title;
    this.content = content;
    this.publishingDate = publishingDate;
    this.publishedBy = publishedBy;
}
public Post(){

}
public int getPostId() {
    return postId;
}
public void setPostId(int post) {
    this.postId = post;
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
public LocalDateTime getPublishingDate() {
    return publishingDate;
}
public void setPublishingDate(LocalDateTime publishingDate) {
    this.publishingDate = publishingDate;
}

public String getPublishedBy(){
    return publishedBy;
}
public void setPublishedBy(String publishedBy){
    this.publishedBy = publishedBy;
}

}


