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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @OneToMany
    private List<Result> result = new ArrayList<>();
    @OneToMany
    private List<ConstituencyVotes> constituencyVotes = new ArrayList<>();

    public Election(String id) {
        this.id = id;
    }

    public Election() {

    }

    public String getId(){return id;}

    public List<Result> getResult(){return result;}
    public List<ConstituencyVotes> getConstituencyVotes(){return constituencyVotes;}

    //test
    @Override
    public String toString() {
        return "You have to create a proper election model yourself!";
    }




}
