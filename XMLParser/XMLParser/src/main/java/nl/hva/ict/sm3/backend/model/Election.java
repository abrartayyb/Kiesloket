package nl.hva.ict.sm3.backend.model;

import java.util.ArrayList;
import java.util.List;


/**
 * This will hold the information for one specific election.<br/>
 * <b>This class is by no means production ready! You need to alter it extensively!</b>
 */
public class Election {
    private final String id;

    private List<Result> result = new ArrayList<>();
    private List<ConstituencyVotes> constituencyVotes = new ArrayList<>();
    private List<MunicipalityPartyVotes>  municipalityPartyVotes = new ArrayList<>();
    private List<MunicipalityCandidateVotes>  municipalityCandidateVotes = new ArrayList<>();
    private List<Municipality> municipality = new ArrayList<>();
    private National national;
    private List<Party> party = new ArrayList<>();



    public Election(String id) {

        this.id = id;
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
