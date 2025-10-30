package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "municipality_party_votes")
public class MunicipalityPartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String registeredName;
    private String municipality;
    private String pollingStation;
    private long votes;

    public MunicipalityPartyVotes(String registeredName, String municipality, String pollingStation, long votes)
    {
     this.registeredName = registeredName;
     this.municipality = municipality;
     this.votes = votes;
     this.pollingStation = pollingStation;

    }

    public MunicipalityPartyVotes() {

    }
    public String getPollingStation() {
        return pollingStation;
    }

    public void setPollingStation(String pollingStation) {}

    public String getMunicipality() {
        return municipality;
    }
    public void setMunicipality(String municipality) {}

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
