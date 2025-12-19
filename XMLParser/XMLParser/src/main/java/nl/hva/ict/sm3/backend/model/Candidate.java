package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String namePrefix;
    private String gender;
    private String locality;
    private String partyId;
    private String party;
    private String candidateIdentifierId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "election_id")
    private Election election;

    public Candidate(String firstName, String lastName, String namePrefix,
                     String gender, String locality, String partyId, String party, String candidateIdentifierId, Election election) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.namePrefix = namePrefix;
        this.gender = gender;
        this.locality = locality;
        this.partyId = partyId;
        this.party = party;
        this.candidateIdentifierId = candidateIdentifierId;
        this.election = election;
    }

    public Candidate() {
    }

    // Getters en setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNamePrefix() {
        return namePrefix;
    }

    public void setNamePrefix(String namePrefix) {
        this.namePrefix = namePrefix;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getCandidateIdentifierId() {
        return candidateIdentifierId;
    }

    public void setCandidateIdentifierId(String candidateIdentifierId) {
        this.candidateIdentifierId = candidateIdentifierId;
    }

    public String getPartyId() {
        return partyId;
    }

    public void setPartyId(String partyId) {
        this.partyId = partyId;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
