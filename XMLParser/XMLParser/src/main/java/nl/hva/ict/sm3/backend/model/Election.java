package nl.hva.ict.sm3.backend.model;

import java.util.ArrayList;
import java.util.List;

/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
public class Election {
    private String partyId;
    private String name;
    private String discription;
    private String partyLeader;

    private List<Party> parties = new ArrayList<>();

    public Election(String partyId, String name, String discription, String partyLeader) {
        this.partyId = partyId;
        this.name = name;
        this.discription =  discription;
        this.partyLeader = partyLeader;


    }

    public Election(String electionId) {
    }

    //test
    @Override
    public String toString() {
        return "You have to create a proper election model yourself!";
    }

    public String getPartyId() {
        return partyId;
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

    public void setPartyLeader(String partyLeader) {
        this.partyLeader = partyLeader;

    }
    public void  setPartyId(String partyId) {
        this.partyId = partyId;


    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public void setParties(List<Party> parties) {
        this.parties = parties;
    }
}
