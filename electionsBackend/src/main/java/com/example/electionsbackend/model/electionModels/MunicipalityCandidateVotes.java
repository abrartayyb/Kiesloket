package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality_candidate_votes")
public class MunicipalityCandidateVotes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String candidateId;

    @ManyToOne
    @JoinColumn(name = "municipality_id", nullable = false)
    private Municipality municipality;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;
    private long votes;

    private String pollingStation;
    
    public MunicipalityCandidateVotes() {
    }

    public MunicipalityCandidateVotes(long votes, Municipality municipality, String candidateId, String pollingStation) {
        this.municipality = municipality;
        this.candidateId = candidateId;
        this.pollingStation = pollingStation;
        this.votes = votes;
    }

    // Getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Municipality getMunicipality() {
        return municipality;
    }

    public void setMunicipality(Municipality municipality) {
        this.municipality = municipality;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public String getPollingStation() {
        return pollingStation;
    }

    public void setPollingStation(String pollingStation) {
        this.pollingStation = pollingStation;
    }

    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
