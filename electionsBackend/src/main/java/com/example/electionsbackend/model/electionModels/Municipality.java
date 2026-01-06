package com.example.electionsbackend.model.electionModels;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "municipality",
        uniqueConstraints = @UniqueConstraint(columnNames = {"election_id", "name"}))
public class Municipality {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long regionNumber;
    private String name;

    @ManyToOne
    @JoinColumn(name = "constituency_id")
    @JsonBackReference
    private Constituency constituency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;

    public Municipality() {
    }

    public Municipality(String name, Constituency constituency, long regionNumber) {
        this.name = name;
        this.constituency = constituency;
        this.regionNumber = regionNumber;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public long getRegionNumber() {
        return regionNumber;
    }

    public void setRegionNumber(long regionNumber) {
        this.regionNumber = regionNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Constituency getConstituency() {
        return constituency;
    }

    public void setConstituency(Constituency constituency) {
        this.constituency = constituency;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}