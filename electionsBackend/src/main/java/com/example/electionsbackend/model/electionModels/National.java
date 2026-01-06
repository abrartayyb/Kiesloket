package com.example.electionsbackend.model.electionModels;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "national",
        uniqueConstraints = @UniqueConstraint(columnNames = {"election_id", "name"}))

public class National {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    @JsonBackReference
    private Election election;

    private String name;
    @OneToMany(mappedBy = "national", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference

    private List<Constituency> constituencies = new ArrayList<>();

    public National() {
    }

    public National(String name) {
        this.name = name;
    }

    // Getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name != null) ? name : "UNKNOWN";
    }

    public List<Constituency> getConstituencies() {
        return constituencies;
    }

    public void setConstituencies(List<Constituency> constituencies) {
        this.constituencies = constituencies;
    }

    public void addConstituency(Constituency constituency) {
        constituencies.add(constituency);
        constituency.setNational(this);
    }

    public void removeConstituency(Constituency constituency) {
        constituencies.remove(constituency);
        constituency.setNational(null);
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}