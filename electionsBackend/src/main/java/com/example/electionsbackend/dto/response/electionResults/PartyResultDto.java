package com.example.electionsbackend.dto.response.electionResults;

public class PartyResultDto {
    private long partyId;
    private String partyName;
    private long totalPartyVotes;
    private String location;

    public String getPartyName() {
        return partyName;
    }

    public long getPartyId() {
        return partyId;
    }

    public long getTotalPartyVotes() {
        return totalPartyVotes;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public void setPartyId(Long partyId) {
        this.partyId = partyId;
    }

    public void setTotalPartyVotes(long totalPartyVotes) {
        this.totalPartyVotes = totalPartyVotes;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
