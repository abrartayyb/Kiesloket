package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String initials;
    private String namePrefix;
    private String gender;
    private String locality;
    private String party;
    private String candidateId;
    private int candidateIdentifierId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;

    public Candidate(String firstName, String lastName, String initials, String namePrefix,
                     String gender, String locality, String party, String candidateId, int candidateIdentifierId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.initials = initials;
        this.namePrefix = namePrefix;
        this.gender = gender;
        this.locality = locality;
        this.party = party;
        this.candidateId = candidateId;
        this.candidateIdentifierId = candidateIdentifierId;
    }

    public Candidate() {
    }

    // Getters en setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getInitials() {
        return initials;
    }

    public void setInitials(String initials) {
        this.initials = initials;
    }

    public String getNamePrefix() {
        return namePrefix;
    }

    public void setNamePrefix(String namePrefix) {
        this.namePrefix = namePrefix;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public int getCandidateIdentifierId() {
        return candidateIdentifierId;
    }

    public void setCandidateIdentifierId(int candidateIdentifierId) {
        this.candidateIdentifierId = candidateIdentifierId;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
