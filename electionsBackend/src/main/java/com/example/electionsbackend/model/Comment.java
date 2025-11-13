package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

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

    public String getUser() {
        return user.getUserName();
    }

    public void setPostId(Integer postId) {
    }
}
