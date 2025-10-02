package nl.hva.ict.sm3.backend.model;

import java.util.ArrayList;
import java.util.List;

/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
public class Election {
    private String id;
    private String name;
    private String discription;
    private String partyLeader;

    private List<Party> parties = new ArrayList<>();

    public Election(String id, String name, String discription, String partyLeader) {
        this.id = id;
        this.name = name;
        this.discription =  discription;
        this.partyLeader = partyLeader;


    }

    public Election(String electionId) {
    }

    @Override
    public String toString() {
        return "You have to create a proper election model yourself!";
    }

    public String getId() {
        return id;
    }

    public String getName(){
        return name;
    }
    public List<Party> getParties() {
        return parties;
    }

    public String getDiscription() {
        return discription;
    }

    public String getPartyLeader() {
        return partyLeader;
    }



}
