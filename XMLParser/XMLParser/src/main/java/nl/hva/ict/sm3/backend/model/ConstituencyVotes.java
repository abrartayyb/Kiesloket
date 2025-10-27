package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name= "constituency_votes")
public class ConstituencyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String registeredName;
    private long votes;

    @ManyToOne(fetch = FetchType.LAZY)
    private Election election;

    public ConstituencyVotes( String registeredName, long votes) {
        this.registeredName = registeredName;
        this.votes = votes;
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

    public void setId(long id) {
        this.id = id;
    }

    public void setRegisteredName(String registeredName) {
        this.registeredName = registeredName;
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
