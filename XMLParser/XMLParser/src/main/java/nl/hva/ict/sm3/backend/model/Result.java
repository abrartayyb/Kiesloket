package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id", referencedColumnName = "id")
    private Election election;




    public Result(String partyName, String firstName, String lastName, String localityName) {
        this.partyName = partyName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.localityName = localityName;


    }

    public Result(){}

    public Result(String partyName) {
    }

    public Result(String firstName, String lastName, String localityName) {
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




}
