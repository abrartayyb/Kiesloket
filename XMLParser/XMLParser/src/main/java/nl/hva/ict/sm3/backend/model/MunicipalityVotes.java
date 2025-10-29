package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality_votes")
public class MunicipalityVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String party;
    private String registeredName;
    private long votes;

    public MunicipalityVotes(String registeredName, String party, long votes)
    {
     this.registeredName = registeredName;
     this.party = party;
     this.votes = votes;
    }

    public MunicipalityVotes() {

    }

    public String getParty(){
    return party;
    }

    public void setParty(String party){
            this.party = party;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getRegisteredName() {
        return registeredName;
    }

    public void setRegisteredName(String registeredName) {
        this.registeredName = registeredName;
    }

    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

}
