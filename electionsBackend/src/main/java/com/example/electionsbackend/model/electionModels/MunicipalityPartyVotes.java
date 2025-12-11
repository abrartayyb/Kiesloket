package com.example.electionsbackend.model.electionModels;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality_party_votes")
public class MunicipalityPartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "party_id")
    private Party party;

    @ManyToOne
    @JoinColumn(name = "municipality_id")
    private Municipality municipality;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "election_id")
    private Election election;
    private long votes;

    public MunicipalityPartyVotes(Party party, Municipality municipality, long votes) {
        this.party = party;
        this.municipality = municipality;
        this.votes = votes;
    }

    public MunicipalityPartyVotes() {}

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public Party getParty() {
        return party;
    }

    public void setParty(Party party) {
        this.party = party;
    }

    public Municipality getMunicipality() {
        return municipality;
    }

    public void setMunicipality(Municipality municipality) {
        this.municipality = municipality;
    }


    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

    public Election getElection() { return election; }
    public void setElection(Election election) { this.election = election; }
}
