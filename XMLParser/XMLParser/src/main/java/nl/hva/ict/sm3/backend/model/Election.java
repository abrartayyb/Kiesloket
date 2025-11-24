package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
@Entity
@Table(name="election")
public class Election {
    @Id
    public String id;

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Result> result = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConstituencyVotes> constituencyVotes = new ArrayList<>();
    public void addResult(Result r) {
        r.setElection(this);
        this.result.add(r);
    }
    public void addConstituencyVote(ConstituencyVotes cv) {
        cv.setElection(this);
        this.constituencyVotes.add(cv);
    }

    public Election(String id) {
        this.id = id;
    }

    public Election() {

    }

    public String getId(){return id;}

    public void setId(String id) {
        this.id = id;
    }

    public List<Result> getResult(){return result;}
    public List<ConstituencyVotes> getConstituencyVotes(){return constituencyVotes;}

    //test
    @Override
    public String toString() {
        return "You have to create a proper election model yourself!";
    }




}
