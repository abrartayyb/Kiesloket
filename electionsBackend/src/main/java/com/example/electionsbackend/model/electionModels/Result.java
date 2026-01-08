package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "result")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String partyName;
    private String firstName;
    private String lastName;
    private String localityName;

    private String candidateId;
    private String partyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;

    public Result(String partyName, String firstName, String lastName, String localityName, String candidateId,
            String partyId, Election election) {
        this.partyName = partyName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.localityName = localityName;
        this.candidateId = candidateId;
        this.partyId = partyId;
        this.election = election;
    }

    public Result() {
    }

    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getLocalityName() {
        return localityName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setLocalityName(String localityName) {
        this.localityName = localityName;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public String getPartyId() {
        return partyId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public void setPartyId(String partyId) {
        this.partyId = partyId;
    }
}
