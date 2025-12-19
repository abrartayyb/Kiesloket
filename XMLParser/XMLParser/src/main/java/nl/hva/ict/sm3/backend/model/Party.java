package nl.hva.ict.sm3.backend.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "party",
        uniqueConstraints = @UniqueConstraint(columnNames = {"election_id", "name"}))
public class Party {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long partyId;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;
    //implement when candidate is made
    @OneToMany(mappedBy = "party", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Candidate> candidate = new ArrayList<>();

    public Party(String name, Long partyId, Election election) {
        this.name = name;
        this.partyId = partyId;
        this.election = election;
    }

    /**
     * This one is used in the tests Abrar has made, DO NOT TOUCH (please)
     * @param name
     */
    public Party(String name){
        this.name = name;
    }

    public Party() {
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }

    public long getPartyId() {
        return partyId;
    }

    public void setPartyId(long partyId) {
        this.partyId = partyId;
    }
}



