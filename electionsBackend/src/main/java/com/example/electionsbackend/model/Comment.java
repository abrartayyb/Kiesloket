package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "commentId")
    private Integer commentId;
    // FIX
//    @ManyToOne
//    @JoinColumn(referencedColumnName = "idPost")
    @Column(name = "postId")
    private Integer postId;
    @Column(name = "user")
    private String user;
    @Column(name = "commentContent", length = 300)
    private String commentContent;
    @CreationTimestamp
    @Column(name = "publishingDate")
    private Timestamp publishingDate;

    public Comment() {
    }

    public Comment(Integer commentId, Integer postId, String user, String commentContent, Timestamp publishingDate) {
        this.commentId = commentId;
        this.postId = postId;
        this.user = user;
        this.commentContent = commentContent;
        this.publishingDate = publishingDate;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public Integer getCommentId() {
        return commentId;
    }

    public Timestamp getPublishingDate() {
        return publishingDate;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public Integer getPostId() {
        return postId;
    }

    public String getUser() {
        return user;
    }
}
