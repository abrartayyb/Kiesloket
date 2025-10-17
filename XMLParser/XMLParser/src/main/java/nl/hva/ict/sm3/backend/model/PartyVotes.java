package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "partyVotes")
public class PartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String partyName;
    private String votes;


    public PartyVotes(String partyName, String votes) {
        this.partyName = partyName;
        this.votes = votes;

    }

    public PartyVotes(){}

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getVotes(){
        return votes;
    }

    public void setVotes(String Votes){
        this.votes = Votes;
    }


}
