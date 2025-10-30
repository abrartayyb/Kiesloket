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


    public Election(String id) {
        this.id = id;
    }

    public String getId(){return id;}

    public List<Result> getResult(){return result;}
    public List<ConstituencyVotes> getConstituencyVotes(){return constituencyVotes;}

    public List<MunicipalityPartyVotes> getMunicipalityPartyVotes() {
        return municipalityPartyVotes;
    }
    public List<MunicipalityCandidateVotes> getMunicipalityCandidateVotes(){
        return  municipalityCandidateVotes;
    }

    //test
    @Override
    public String toString() {
        return "You have to create a proper election model yourself!";
    }




}
