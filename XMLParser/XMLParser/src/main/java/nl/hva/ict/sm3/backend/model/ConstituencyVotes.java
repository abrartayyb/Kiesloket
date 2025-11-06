package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name= "constituency_votes")
public class ConstituencyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String registeredName;
    private long votes;
    private String contestName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id", referencedColumnName = "id")
    private Election election;

    public ConstituencyVotes( String registeredName, long votes, String contestName) {
        this.registeredName = registeredName;
        this.votes = votes;
        this.contestName = contestName;

    }

    public ConstituencyVotes() {
    }



    public long getId() {
        return id;
    }

    public String getRegisteredName() {
        return registeredName;
    }

    public long getVotes() {
        return votes;
    }

    public String getContestName() { return contestName;}

    public void setContestName(String contestName) {this.contestName = contestName;}

    public void setRegisteredName(String registeredName) {
        this.registeredName = registeredName;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

    public Election getElection() {
        return this.election;
    }
    public void setElection(Election election) {
        this.election = election;
    }
}
