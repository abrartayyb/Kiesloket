package nl.hva.ict.sm3.backend.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
@Entity
@Table(name="election")
public class Election {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @OneToMany
    private List<Result> result = new ArrayList<>();
    @OneToMany
    private List<ConstituencyVotes> constituencyVotes = new ArrayList<>();
    private List<MunicipalityPartyVotes>  municipalityPartyVotes = new ArrayList<>();
    private List<MunicipalityCandidateVotes>  municipalityCandidateVotes = new ArrayList<>();
    private List<Municipality> municipality = new ArrayList<>();
    private National national;
    private List<Party> party = new ArrayList<>();



    public Election(String id) {

        this.id = id;
    }

    public Election() {

    }

    public String getId(){return id;}

    public List<Result> getResult(){return result;}
    public List<ConstituencyVotes> getConstituencyVotes(){return constituencyVotes;}
    public List<Municipality> getMunicipality(){return municipality;}
    public List<MunicipalityPartyVotes> getMunicipalityPartyVotes() {
        return municipalityPartyVotes;
    }
    public List<MunicipalityCandidateVotes> getMunicipalityCandidateVotes(){
        return  municipalityCandidateVotes;
    }
    public National getNational() {
        return national;
    }

    public List<Party> getParty() {
        return party;
    }

//    public List<Candidate> getCandidate() {
//        return candidate;
//    }
    //test
    @Override
    public String toString() {
        return null;
    }


    public void setNational(National national) {
        this.national = national;
    }
}
