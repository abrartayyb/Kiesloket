package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "partyVotes")
public class PartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private String partyName;
    private String votes;


    public PartyVotes( String partyName, String votes, String id ) {
        this.id = id;
        this.partyName = partyName;
        this.votes = votes;

    }

    public PartyVotes(){}

    public String id(){return id;}
    public void setId(String id){this.id = id;}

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
