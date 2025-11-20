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
        try {
            List<ConstituencyVotes> result = conRepo.findAll();
            // check: if data exist
            if(result.isEmpty()) {
                System.out.println("No Constituency votes found in the database");
                return List.of(); // return an empty list.
            }
            return result;
        } catch (Exception e) {
            // for diagnosing exceptions, where and what happened.
            e.printStackTrace();
            return List.of();
        }


    }

    public List<ConstituencyVotes> getByElection(String electionId) {
        try{
            List<ConstituencyVotes> electionResult = conRepo.findAllByElection_Id(electionId);

            if(electionResult.isEmpty()) {
                System.out.println("No Constituency votes found in the database");
                return List.of();

            }
            return electionResult;
        } catch(Exception e) {
            e.printStackTrace();
            return List.of();
        }

    }


    public List<ConstituencyVotes> getByContestName(String contestName, String electionId) {
        try{
            List<ConstituencyVotes> contestResult =conRepo.findAllByElection_IdAndContestName(contestName, electionId);

            if(contestResult.isEmpty()) {
                System.out.println("No Constituency votes found in the database");
                return List.of();
            }
            return contestResult;
        } catch(Exception e){
            e.printStackTrace();
            return List.of();
        }

    }

}
