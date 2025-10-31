package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "candidate_votes")
public class CandidateVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String candidateId;
    private String nationalId;
    private String constituencyId;
    private String municipalityId;
    private String pollingStationId;
    private long votes;

    public CandidateVotes( long votes, String municipalityId, String nationalId, String constituencyId, String pollingStationId,  String candidateId)
    {
        this.candidateId = candidateId;
        this.municipalityId = municipalityId;
        this.nationalId = nationalId;
        this.constituencyId = constituencyId;
        this.pollingStationId = pollingStationId;
        this.votes = votes;
    }

    public CandidateVotes() {

    }

    public String getMunicipalityId() {
        return municipalityId;
    }

    public void setMunicipalityId(String municipalityId) {}

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }



    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getConstituencyId() {
        return constituencyId;
    }

    public void setConstituencyId(String constituencyId) {
        this.constituencyId = constituencyId;
    }

    public String getPollingStationId() {
        return pollingStationId;
    }

    public void setPollingStationId(String pollingStationId) {
        this.pollingStationId = pollingStationId;
    }
}
