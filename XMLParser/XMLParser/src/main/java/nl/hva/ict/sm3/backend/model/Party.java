package nl.hva.ict.sm3.backend.model;

public class Party {
    private int partyId;
    private String name;
    private String discription;
    private String partyLeader;

    public Party(int partyId, String name,  String discription, String partyLeader) {
        this.partyId = partyId;
        this.name = name;
        this.discription = discription;
        this.partyLeader = partyLeader;
    }

    public Party(String registerdAppelation) {
    }

    public int getPartyId() {
        return partyId;
    }

    public String getName() {
        return name;
    }

    public String getDiscription() {
        return discription;
    }
    public String getPartyLeader() {
        return partyLeader;
    }
}
