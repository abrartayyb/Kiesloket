package com.example.electionsbackend.dto.request;

public class NewReportDto {
    private String reportContent;
    private String username;

    // Required no-args constructor for JSON deserialization
    public NewReportDto() {
    }

    public void setReportContent(String reportContent, String username) {
        this.reportContent = reportContent;
        this.username = username;
    }

    public String getReportContent() {
        return reportContent;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setReportContent(String reportContent) {
        this.reportContent = reportContent;
    }
}


