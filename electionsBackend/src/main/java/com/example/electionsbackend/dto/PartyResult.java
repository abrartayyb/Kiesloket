package com.example.electionsbackend.dto;

/**
 * data class, DTO for one party result.
 * It holds a party name and a number of seats.
 * It has an empty and a full constructor, plus getters/setters for JSON use in Spring.
 */
public class PartyResult {
    public String party;
    public int seats;

    public PartyResult() {
    }

    public PartyResult(String party, int seats) {
        this.party = party;
        this.seats = seats;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}
