package nl.hva.ict.sm3.backend.service;

import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ConstituencyService{

    private final ConstituencyVotesRepository conRepo;
    public ConstituencyService(ConstituencyVotesRepository conRepo) {
        this.conRepo = conRepo;
    }

    /**
     * returns all constituency records in the database
     * @return a list of constituencyVotes
     */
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

    /**
     *
     * @param electionId
     * @return
     *get all constituency vote results for one election
     */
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


    /**
     *Returns all constituency vote records for one election and one contest
     * @param electionId id of election
     * @param contestName name constituency
     * @return a list of constituencyVotes for that election and contest
     *
     */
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

    /**
     *
     * @param electionId
     * @param contestName
     * @return
     * Returns the top 3 parties for one constitency
     * inside one election
     */
    public List<HomePartyRecord> getTopParties(String electionId, String contestName) {

        try{
            // get all vote rows from the database that match this election and constituency.
            // list is mutable because of using arrayList (without immutable).
        List<ConstituencyVotes> votes =
               new ArrayList<>( conRepo.findAllByElection_IdAndContestName(electionId, contestName));

        if(votes.isEmpty()) {
            return List.of();
        }

        // sort list descending by votes
            // based on geeksForGeeks: How to Sort an ArrayList of Objects by Property in Java?
            votes.sort(new Comparator<ConstituencyVotes>() {
                public int compare(ConstituencyVotes a, ConstituencyVotes b) {
                    return b.getVotes() - a.getVotes();
                }
            });

            // create a new list for the top 3 DTO results
            List<HomePartyRecord> top3 = getHomePartyRecords(votes);

            return top3;

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    private static List<HomePartyRecord> getHomePartyRecords(List<ConstituencyVotes> votes) {
        List<HomePartyRecord> top3 = new ArrayList<>();

        // take only first 3 items
        for (int i = 0; i < votes.size() && i < 3; i++) {
            ConstituencyVotes v = votes.get(i);

            // mapping object to DTO
            // based on GFG, "Ways to Copy List in Java"
            top3.add(new HomePartyRecord(
                    v.getRegisteredName(),
                    v.getVotes(),
                    v.getContestName()
            ));
        }
        return top3;
    }

    /**
     *
     * @param electionId
     * @return
     * gets the top 3 for every constituency in the election
     * This method creates an object that stores:
     * key: contestName
     * value: the top 3 parties for that constituency
     */
    public Map<String, List<HomePartyRecord>> getAllTopThree(String electionId) {
        try {
            // get all vote rows from the database for this election(23)
            List<ConstituencyVotes> allVotes = conRepo.findAllByElection_Id(electionId);
            // return map if nothing found
            if (allVotes.isEmpty()){
                return Map.of();
            }

            /**
             * map: is like mini-db in memory
             * hashmap: is a simple version of a map
             * the result put
             */
            Map<String, List<HomePartyRecord>> result = new HashMap<>();

            // loop over every row that exists
            for (ConstituencyVotes vote : allVotes) {
                // name of constituency
                String contest = vote.getContestName();
                /**
                 * containsKey checks:
                 * did we calculate the top 3 for this constituency?
                 * no? then calculate
                 */
                if (!result.containsKey(contest)) {
                    // get top 3 parties
                    List<HomePartyRecord> topThree = getTopParties(electionId, contest);
                    // store then inside map
                    result.put(contest, topThree);
                }
            }

            return result;

        } catch (Exception e) {
            e.printStackTrace();    
            return Map.of();
        }
    }



}
