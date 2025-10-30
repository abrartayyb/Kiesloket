package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality_candidate_votes")
public class MunicipalityCandidateVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String registeredName;
    private String municipality;
    private String candidateId;
    private long votes;

    public MunicipalityCandidateVotes(String registeredName, long votes, String municipality, String candidateId)
    {
        this.registeredName = registeredName;
        this.votes = votes;
        this.municipality = municipality;
        this.candidateId = candidateId;
    }

    public MunicipalityCandidateVotes() {

    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {}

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

    public String getRegisteredName() {
        return registeredName;
    }

    public void setRegisteredName(String registeredName) {
        this.registeredName = registeredName;
    }

    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }

}
