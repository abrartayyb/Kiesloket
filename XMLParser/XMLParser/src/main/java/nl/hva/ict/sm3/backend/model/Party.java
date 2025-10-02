package nl.hva.ict.sm3.backend.model;

public class Party {
    private int id;
    private String name;
    private String discription;
    private String partyLeader;

    public Party(int id, String name,  String discription, String partyLeader) {
        this.id = id;
        this.name = name;
        this.discription = discription;
        this.partyLeader = partyLeader;
    }

    public Party(String registerdAppelation) {
    }

    public int getId() {
        return id;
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
