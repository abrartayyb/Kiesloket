package com.example.electionsbackend.dto.response.electionResults;

import java.util.Date;

public class ElectionInformationDto {
    private long electionId;
    private Date electionDate;
    private String electionName;
    private Long totalVotes;

    public long getElectionId() {
        return electionId;
    }

    public void setElectionId(long electionId) {
        this.electionId = electionId;
    }

    public Date getElectionDate() {
        return electionDate;
    }

    public void setElectionDate(Date electionDate) {
        this.electionDate = electionDate;
    }

    public String getElectionName() {
        return electionName;
    }

    public void setElectionName(String electionName) {
        this.electionName = electionName;
    }

    public void setTotalVotes(Long totalVotes) {
        this.totalVotes = totalVotes;
    }

    public Long getTotalVotes() {
        return totalVotes;
    }
}
