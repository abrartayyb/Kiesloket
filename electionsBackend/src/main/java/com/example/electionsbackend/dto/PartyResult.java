package com.example.electionsbackend.dto;

public class PartyResult {
    public String Party;
    public int seats;
    public  PartyResult() {
    }
    public PartyResult(String party, int seats) {
        this.Party = party;
        this.seats = seats;
    }
    public String getParty() {
        return Party;
    }
    public void setParty(String party) {
        Party = party;
    }
}
