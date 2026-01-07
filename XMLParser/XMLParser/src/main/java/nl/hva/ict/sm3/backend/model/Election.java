package nl.hva.ict.sm3.backend.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
@Entity
@Table(name = "election")
public class Election {
    @Id
    private String id;

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Result> result = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Candidate> candidate = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConstituencyVotes> constituencyVotes = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MunicipalityPartyVotes> municipalityPartyVotes = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MunicipalityCandidateVotes> municipalityCandidateVotes = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PollingStationPartyVotes> PollingStationPartyVotes = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PollingStationCandidateVotes> PollingStationCandidateVotes = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NationalVotes> nationalVotes = new ArrayList<>();

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ElectionInformation> electionInformation = new ArrayList<>();

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Municipality> municipality = new ArrayList<>();
    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Constituency> constituency = new ArrayList<>();

    @OneToOne(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private National national;


    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Party> party = new ArrayList<>();


    public Election(String id) {

        this.id = id;
    }

    public Election() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Candidate> getCandidates() {
        return candidate;
    }

    public List<Result> getResult() {
        return result;
    }

    public List<ConstituencyVotes> getConstituencyVotes() {
        return constituencyVotes;
    }

    public List<Municipality> getMunicipality() {
        return municipality;
    }

    public List<Constituency> getConstituency() {
        return constituency;
    }

    public List<MunicipalityPartyVotes> getMunicipalityPartyVotes() {
        return municipalityPartyVotes;
    }

    public List<MunicipalityCandidateVotes> getMunicipalityCandidateVotes() {
        return municipalityCandidateVotes;
    }

    public List<PollingStationCandidateVotes> getPollingStationCandidateVotes() {
        return PollingStationCandidateVotes;
    }

    public List<PollingStationPartyVotes> getPollingStationPartyVotes() {
        return PollingStationPartyVotes;
    }

    public List<NationalVotes> getNationalVotes() {
        return nationalVotes;
    }

    public List<ElectionInformation> getElectionInformation() {
        return electionInformation;
    }

    public National getNational() {
        return national;
    }

    public List<Party> getParty() {
        return party;
    }

    public void addResult(Result r) {
        r.setElection(this);
        this.result.add(r);
    }

    public void addMunicipalityPartyVotes(MunicipalityPartyVotes mpv) {
        mpv.setElection(this);
        this.municipalityPartyVotes.add(mpv);
    }

    public void addMunicipalityCandidateVotes(MunicipalityCandidateVotes mcv) {
        mcv.setElection(this);
        this.municipalityCandidateVotes.add(mcv);
    }

    @Override
    public String toString() {
        return null;
    }


    public void setNational(National national) {
        this.national = national;
    }


    public void addConstituencyVote(ConstituencyVotes cv) {
        cv.setElection(this);
        this.constituencyVotes.add(cv);


    }

    public void addConstituency(Constituency c) {
        c.setElection(this);
        this.constituency.add(c);

    }

    public void addMunicipality(Municipality m) {
        m.setElection(this);
        this.municipality.add(m);

    }

    public void addParty(Party p) {
        p.setElection(this);
        this.party.add(p);

    }

    public void addPollingStationPartyVotes(PollingStationPartyVotes pvpv) {
        pvpv.setElection(this);
        this.PollingStationPartyVotes.add(pvpv);
    }

    public void addPollingStationCandidateVotes(PollingStationCandidateVotes pvcv) {
        pvcv.setElection(this);
        this.PollingStationCandidateVotes.add(pvcv);
    }

    public void addNationalVotes(NationalVotes nv) {
        nv.setElection(this);
        this.nationalVotes.add(nv);
    }

    public void addElectionInformation(ElectionInformation info) {
        info.setElection(this);
        this.electionInformation.add(info);
    }
}