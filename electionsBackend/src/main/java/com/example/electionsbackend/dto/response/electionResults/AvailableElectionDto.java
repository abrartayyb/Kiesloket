package com.example.electionsbackend.dto.response.electionResults;

import java.util.Date;

public class AvailableElectionDto {
    private String electionId;
    private String electionName;
    private Date electionDate;

    public AvailableElectionDto() {
    }

    public AvailableElectionDto(String electionId, String electionName, Date electionDate) {
        this.electionId = electionId;
        this.electionName = electionName;
        this.electionDate = electionDate;
    }

    public String getElectionId() {
        return electionId;
    }

    public void setElectionId(String electionId) {
        this.electionId = electionId;
    }

    public String getElectionName() {
        return electionName;
    }

    public void setElectionName(String electionName) {
        this.electionName = electionName;
    }

    public Date getElectionDate() {
        return electionDate;
    }

    public void setElectionDate(Date electionDate) {
        this.electionDate = electionDate;
    }
}
