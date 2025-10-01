package com.example.electionsbackend.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "Post")
public class Post {
    @Id
    @Column (name = "idPost", nullable = false, unique = true)
    private int postId;

    @Column (name = "title", nullable = false, length = 60)
    private String title;

    @Column ( name = "content", nullable = false, length = 120)
    private String content;

    @Column (name = "publishingDate", nullable = false)
    private Date publishingDate;

    @Column (name ="publishedBy", nullable = false)
    private String publishedBy;


public Post(int postId, String title, String content, Date publishingDate, String publishedBy) {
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
public Date getPublishingDate() {
    return publishingDate;
}
public void setPublishingDate(Date publishingDate) {
    this.publishingDate = publishingDate;
}

public String getPublishedBy(){
    return publishedBy;
}
public void setPublishedBy(String publishedBy){
    this.publishedBy = publishedBy;
}

}

//        `published_by` VARCHAR(45) NOT NULL,
//PRIMARY KEY (`idPost`),
//UNIQUE INDEX `idPost_UNIQUE` (`idPost` ASC) VISIBLE,
//INDEX `published_by_idx` (`published_by` ASC) VISIBLE,
//CONSTRAINT `published_by`
//FOREIGN KEY (`published_by`)
//REFERENCES `kiesloket`.`User` (`username`)
//ON DELETE NO ACTION
//ON UPDATE NO ACTION)
//ENGINE = InnoDB;
//
