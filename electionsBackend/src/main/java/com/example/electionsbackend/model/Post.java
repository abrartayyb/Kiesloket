package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
/**
JPA entity mapped to the post table with an auto increment id.
Stores title, content, publishingDate, auto set with @CreationTimestamp and publishedBy.
Constructors and getters/setters let JPA (and JSON) read and write the data.
*/

@Entity
@Table(name = "post")
public class Post {

    @Id
    // remove the names!
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    @Column(name = "idpost", nullable = false, unique = true)
    private int postId;

    @Column (name = "title", nullable = false, length = 60)
    private String title;

    @Column ( name = "content", nullable = false, length = 120)
    private String content;

    @CreationTimestamp
    @Column(name = "publishing_date", nullable = false, updatable = false)
    private Timestamp publishingDate;

    // type  user
    // many to one
    @Column (name ="published_by", nullable = true, length = 45)
    private String publishedBy;

    public Post(int postId, String title, String content, Timestamp publishingDate, String publishedBy) {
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

//public String getTitle() {
//    return title;
//}
public void setTitle(String title) {
    this.title = title;
}

public String getContent() {
    return content;
}
public void setContent(String content) {
    this.content = content;
}
public Timestamp getPublishingDate() {
    return publishingDate;
}
public void setPublishingDate(Timestamp publishingDate) {
    this.publishingDate = publishingDate;
}

public String getPublishedBy(){
    return publishedBy;
}
public void setPublishedBy(String publishedBy){
    this.publishedBy = publishedBy;
}

}


