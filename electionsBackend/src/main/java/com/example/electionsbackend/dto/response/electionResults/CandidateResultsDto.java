package com.example.electionsbackend.dto.response.electionResults;

public class CandidateResultsDto {
    String candidateId;
    String candidateName;
    String party;
    Long candidateVotes;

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
}
