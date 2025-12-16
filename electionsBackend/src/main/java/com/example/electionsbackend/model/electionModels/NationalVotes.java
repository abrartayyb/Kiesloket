package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class NationalVotes {
    // generated id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rejectedReason")
    private String rejectedReason;

    @Column(name = "uncountedReason")
    private String uncountedReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "electionId", referencedColumnName = "id", nullable = false)
    private Election election;

    // Store party ID directly as a Long (affiliation ID from XML)
    // This stores the party's affiliation ID, not the database primary key
    @Column(name = "party_id", nullable = true)
    private Long partyId;

    // candidate id, currently does not exist so can't be joined -- candidateIs
    // shortcode
    @Column(name = "candidateId")
    private String candidateId;

    // amount of votes
    @Column(name = "totalVotes")
    private Long totalVotes;

    // Default constructor required by JPA
    public NationalVotes() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getPartyId() {
        return partyId;
    }

    public void setPartyId(Long partyId) {
        this.partyId = partyId;
    }

    public Long getTotalVotes() {
        return totalVotes;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public void setTotalVotes(Long totalVotes) {
        this.totalVotes = totalVotes;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }

    public String getRejectedReason() {
        return rejectedReason;
    }

    public void setRejectedReason(String rejectedReason) {
        this.rejectedReason = rejectedReason;
    }

    public String getUncountedReason() {
        return uncountedReason;
    }

    public void setUncountedReason(String uncountedReason) {
        this.uncountedReason = uncountedReason;
    }
}