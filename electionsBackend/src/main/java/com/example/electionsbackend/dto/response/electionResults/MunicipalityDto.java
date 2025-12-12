package com.example.electionsbackend.dto.response.electionResults;

public class MunicipalityDto {
    private Long municipalityId;
    private String constituencyName;
    private String municipalityName;
    private Long totalMunicipalityVotes;

    public String getConstituencyName() {
        return constituencyName;
    }

    public String getMunicipalityName() {
        return municipalityName;
    }

    public Long getMunicipalityId() {
        return municipalityId;
    }

    public void setConstituencyName(String constituencyName) {
        this.constituencyName = constituencyName;
    }

    public void setMunicipalityName(String municipalityName) {
        this.municipalityName = municipalityName;
    }

    public void setMunicipalityId(Long municipalityId) {
        this.municipalityId = municipalityId;
    }

    public Long getTotalMunicipalityVotes() {
        return totalMunicipalityVotes;
    }

    public void setTotalMunicipalityVotes(Long totalMunicipalityVotes) {
        this.totalMunicipalityVotes = totalMunicipalityVotes;
    }
}
