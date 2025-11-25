package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

@Entity
public class NationalVotes {
    // generated id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rejectedReason;
    @OneToOne
    @JoinColumn(name = "electionId", referencedColumnName = "id")
    private Election election;
    // associated id (party id) -- would have liked to have done this through the candidateId instead to prevent double data., but alas
    @OneToOne
    @JoinColumn(name = "partyId", referencedColumnName = "id")
    private Party affiliationId;
    // candidate id, currently does not exist so can't be joined -- candidateIs shortcode
    private String candidateId;
    // amount of votes
    private Long totalVotes;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Party getAffiliationId() {
        return affiliationId;
    }

    public Long getTotalVotes() {
        return totalVotes;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public void setAffiliationId(Party partyId) {
        this.affiliationId = partyId;
    }

    public void setTotalVotes(Long totalVotes) {
        this.totalVotes = totalVotes;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
