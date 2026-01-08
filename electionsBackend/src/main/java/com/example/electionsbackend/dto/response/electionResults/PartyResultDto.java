package com.example.electionsbackend.dto.response.electionResults;

public class PartyResultDto {
    private long partyId;
    private String partyName;
    private long totalPartyVotes;
    private String location;
    // Percentage of votes this party has out of the total (0-100)
    private double votePercentage;
    // Optional: visualization metadata (color, seats, trends, etc.)
    private VisualizationMetadataDto visualizationMetadata;
    // Optional: reason for rejected or uncounted votes
    private String rejectedReason;
    private String uncountedReason;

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

    public double getVotePercentage() {
        return votePercentage;
    }

    public void setVotePercentage(double votePercentage) {
        this.votePercentage = votePercentage;
    }

    public VisualizationMetadataDto getVisualizationMetadata() {
        return visualizationMetadata;
    }

    public void setVisualizationMetadata(VisualizationMetadataDto visualizationMetadata) {
        this.visualizationMetadata = visualizationMetadata;
    }

    public String getRejectedReason() {
        return rejectedReason;
    }

    public void setRejectedReason(String rejectedReason) {
        this.rejectedReason = rejectedReason;
    }

    public String getUncountedReason() {
        return uncountedReason;
    }

    public void setUncountedReason(String uncountedReason) {
        this.uncountedReason = uncountedReason;
    }
}
