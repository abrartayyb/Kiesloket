package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "result")
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String partyName;
    private String firstName;
    private String lastName;
    private String localityName;
//    private long votes;


    public Result(String partyName, String firstName, String lastName, String localityName) {
        this.partyName = partyName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.localityName = localityName;

//        this.votes = votes;

    }

    public Result(){}

//    public PartyVotes(long votes) {
//    }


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

//    public long getVotes(){
//        return votes;
//    }
//
//    public void setVotes(long Votes){
//        this.votes = Votes;
//    }


}
