package com.example.electionsbackend.dto.request;

import com.example.electionsbackend.model.ReportReason;

public class NewReportDto {

    private String reportContent;
    private ReportReason reportReason;
    private Integer commentId;

    public NewReportDto() {
    }

    public String getReportContent() {
        return reportContent;
    }

    public void setReportContent(String reportContent) {
        this.reportContent = reportContent;
    }

    public ReportReason getReportReason() {
        return reportReason;
    }

    public void setReportReason(ReportReason reportReason) {
        this.reportReason = reportReason;
    }

    public Integer getCommentId() {
        return commentId;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }
}
