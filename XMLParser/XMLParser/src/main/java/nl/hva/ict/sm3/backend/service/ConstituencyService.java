package nl.hva.ict.sm3.backend.service;

import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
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


    public List<ConstituencyVotes> getByContestName(String electionId, String contestName) {
        try{
            List<ConstituencyVotes> contestResult =conRepo.findAllByElection_IdAndContestName(electionId, contestName);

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

    public List<HomePartyRecord> getTopParties(String electionId, String contestName) {

        try{
            // fetch entities from db
        List<ConstituencyVotes> list =
                conRepo.findAllByElection_IdAndContestName(electionId, contestName);

        if(list.isEmpty()) {
            System.out.println("No Constituency votes found in the database");
            return List.of();
        }

        // convert, sort and take top 3 votes
        return list.stream()
                .sorted((a, b) -> b.getVotes() - a.getVotes()) // sort by voes DESC
                .limit(3)  // take top 3
                .map(v -> new HomePartyRecord(v.getRegisteredName(), v.getVotes(), v.getContestName()))// convert entity to dto(record)
                .toList();
    }catch(Exception e){
        e.printStackTrace();
        return List.of();
        }
    }



}
