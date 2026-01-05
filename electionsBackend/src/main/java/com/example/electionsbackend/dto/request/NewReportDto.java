package com.example.electionsbackend.dto.request;

import com.example.electionsbackend.model.ReportReason;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class NewReportDto {

    @Size(max = 500, message = "Report content cannot exceed 500 characters")
    private String reportContent;

    @NotBlank(message = "Report reason is required")
    private ReportReason reportReason;

    @NotNull(message = "Comment ID is required")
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
