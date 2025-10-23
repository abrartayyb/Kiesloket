package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name= " constituencyVotes")
public class ConstituencyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String RegisteredName;
    private long votes;

    public ConstituencyVotes( String registeredName, long votes) {
        RegisteredName = registeredName;
        this.votes = votes;
    }

    public ConstituencyVotes() {
    }

    public long getId() {
        return id;
    }

    public String getRegisteredName() {
        return RegisteredName;
    }

    public long getVotes() {
        return votes;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setRegisteredName(String registeredName) {
        RegisteredName = registeredName;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }
}
