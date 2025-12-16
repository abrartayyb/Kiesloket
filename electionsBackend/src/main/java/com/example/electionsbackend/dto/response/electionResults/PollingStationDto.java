package com.example.electionsbackend.dto.response.electionResults;

public class PollingStationDto {
    private Long pollingStationId;
    private String pollingStation;
    private String municipalityName;
    private Long totalPollingStationVotes;

    public Long getPollingStationId() {
        return pollingStationId;
    }

    public String getMunicipalityName() {
        return municipalityName;
    }

    public String getPollingStation() {
        return pollingStation;
    }

    public void setMunicipalityName(String municipalityName) {
        this.municipalityName = municipalityName;
    }

    public void setPollingStation(String pollingStation) {
        this.pollingStation = pollingStation;
    }

    public void setPollingStationId(Long pollingStationId) {
        this.pollingStationId = pollingStationId;
    }

    public Long getTotalPollingStationVotes() {
        return totalPollingStationVotes;
    }

    public void setTotalPollingStationVotes(Long totalPollingStationVotes) {
        this.totalPollingStationVotes = totalPollingStationVotes;
    }
}
