package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class ElectionInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "electionId", referencedColumnName = "id", nullable = false)
    private Election election;
    private Date electionDate;
    private String electionName;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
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
}
