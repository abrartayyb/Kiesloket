package com.example.electionsbackend.dto.response.electionResults;

public class CandidateResultsDto {
    private String candidateId;
    private String candidateName;
    private String party;
    private Long candidateVotes;
    // Percentage of total candidate votes (0-100) within the current data level
    private double votePercentage;

    public String getCandidateId() {
        return candidateId;
    }
    public Long getCandidateVotes() {
        return candidateVotes;
    }
    public String getCandidateName() {
        return candidateName;
    }

    public String getParty() {
        return party;
    }

    public double getVotePercentage() {
        return votePercentage;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public void setCandidateVotes(Long candidateVotes) {
        this.candidateVotes = candidateVotes;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public void setVotePercentage(double votePercentage) {
        this.votePercentage = votePercentage;
    }
}
