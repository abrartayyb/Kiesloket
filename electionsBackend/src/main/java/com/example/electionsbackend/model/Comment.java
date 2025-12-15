package com.example.electionsbackend.model;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer commentId;

    // Use entity references for relationships and specify the join column and referenced column name
    @ManyToOne
    @JoinColumn(name = "post_id", referencedColumnName = "idPost")
    private Post post;

    @ManyToOne
    @JoinColumn(name = "username", referencedColumnName = "username")
    private User user;

    @Column(length = 300)
    private String commentContent;

    @CreationTimestamp
    @Column
    private Timestamp publishingDate;

    public Comment() {
    }

    public Comment(Integer commentId, Post post, User user, String commentContent, Timestamp publishingDate) {
        this.commentId = commentId;
        this.post = post;
        this.user = user;
        this.commentContent = commentContent;
        this.publishingDate = publishingDate;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }


    public void setPost(Post post) {
        this.post = post;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public void setUser(User user) {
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

    public Post getPost() {
        return post;
    }

    public User getUser() {
        return user;
    }

    public String getUsername() {
        return user != null ? user.getUsername() : null;
    }

    public void setPostId(Integer postId) {
        if (this.post == null) {
            this.post = new Post();
        }
        this.post.setPostId(postId);
    }
}
