package nl.hva.ict.sm3.backend.service;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConstituencyService{


    private final ConstituencyVotesRepository conRepo;

    public ConstituencyService(ConstituencyVotesRepository conRepo) {
        this.conRepo = conRepo;
    }

    public List<ConstituencyVotes>getAllConstituencies() {
        // Fetch all data
       return conRepo.findAll();

    }

    public List<ConstituencyVotes> getByElection(String electionId) {
        return conRepo.findAllByElection_Id(electionId);
    }


    public List<ConstituencyVotes> getByContestName(String contestName, String electionId) {

        return conRepo.findAllByElection_IdAndContestName(contestName,  electionId);
    }

}
