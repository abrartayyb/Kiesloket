package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;
@Entity
@Table(name = "municipality_party_votes")
public class MunicipalityPartyVotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "party_id")
    private Party party;

    @ManyToOne
    @JoinColumn(name = "municipality_id")
    private Municipality municipality;

    private long votes;
    private String pollingStation;

    public MunicipalityPartyVotes(Party party, Municipality municipality, long votes, String pollingStation) {
        this.party = party;
        this.municipality = municipality;
        this.votes = votes;
        this.pollingStation = pollingStation;
    }

    public MunicipalityPartyVotes() {}

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public Party getParty() {
        return party;
    }

    public void setParty(Party party) {
        this.party = party;
    }

    public Municipality getMunicipality() {
        return municipality;
    }

    public void setMunicipality(Municipality municipality) {
        this.municipality = municipality;
    }

    public String getPollingStation() {
        return pollingStation;
    }

    public void setPollingStation(String pollingStation) {
        this.pollingStation = pollingStation;
    }

    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }
}
