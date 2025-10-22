package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "partyVotes")
public class PartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String partyName;
    private long votes;


    public PartyVotes( String partyName, long votes) {
        this.partyName = partyName;
        this.votes = votes;

    }

    public PartyVotes(){}

    public PartyVotes(long votes) {
    }


    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public long getVotes(){
        return votes;
    }

    public void setVotes(long Votes){
        this.votes = Votes;
    }


}
