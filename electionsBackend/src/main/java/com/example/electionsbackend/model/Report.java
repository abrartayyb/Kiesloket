package com.example.electionsbackend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;



import java.sql.Timestamp;


@Entity
@Table(name = "report")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    @Column(name = "idreport", nullable = false, unique = true)
    private int reportId;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "comment_id", nullable = false)
    private Comment comment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "username", referencedColumnName = "username")
    private User user;

    @Column
    @Enumerated(EnumType.STRING)
    private ReportReason reportReason;

    @Column(length = 300)
    private String reportContent;

    @CreationTimestamp
    @Column
    private Timestamp publishingDate;

    public Report(int reportId) {
        this.reportId = reportId;
        this.comment = comment;
        this.user = user;
        this.reportReason = reportReason;
        this.reportContent = reportContent;
        this.publishingDate = publishingDate;


    }

    public Report() {

    }

    public int getReportByReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }
    public Comment getComment() {
        return comment;
    }
    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ReportReason getReportReason() {
        return reportReason;
    }

    public void setReportReason(ReportReason reportReason) {
        this.reportReason = reportReason;
    }

    public String getReportContent() {
        return reportContent;
    }

    public void setReportContent(String reportContent) {
        this.reportContent = reportContent;
    }

    public Timestamp getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(Timestamp publishingDate) {
        this.publishingDate = publishingDate;
    }
}