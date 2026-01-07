package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.*;

@Entity
@Table(name = "constituency_votes")
public class ConstituencyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "party_id")
    private Party party;
    private int votes;
    private String contestName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;

    public ConstituencyVotes(Party party, int votes, String contestName) {
        this.party = party;
        this.votes = votes;
        this.contestName = contestName;

    }

    public ConstituencyVotes() {
    }

    public long getId() {
        return id;
    }

    public Party getParty() {
        return party;
    }

    public int getVotes() {
        return votes;
    }

    public String getContestName() {
        return contestName;
    }

    public void setContestName(String contestName) {
        this.contestName = contestName;
    }

    public void setParty(Party party) {
        this.party = party;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    public Election getElection() {
        return this.election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
