package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.PartyVotes;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.Objects;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchResultTransformer implements VotesTransformer, TagAndAttributeNames {
    private final Election election;

    /**
     * Creates a new transformer for handling the votes at the results. It expects an instance of
     * Election that can be used for storing the results. The results contain either which party has candidates who
     * have been elected or the candidates who are elected.
     * @param election the election in which the votes wil be stored.
     */
    public DutchResultTransformer(Election election) {
        this.election = election;
    }
    Logger log = null;
    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {

        String partyName = electionData.get(REGISTERED_NAME);
        String partyId = electionData.get(AFFILIATION_IDENTIFIER_ID);
//        String votesStr = Objects.requireNonNull(electionData.get(TagAndAttributeNames.VALID_VOTES), "no votes");
        var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
        System.out.print("votes: " + votesStr);
        long votes = Long.parseLong(votesStr);
        PartyVotes partyVotes = new PartyVotes(partyName, votes);
        election.getPartyVotesList().add(partyVotes);

        if (votes < 0) {

            log.error("there are no votes", votes);
        }

            //        if(!aggregated) return;
//        // if registered_app is empty try then with reg_name(key)
//        // first the fallback and then the check
//        String partyName = electionData.get(REGISTERED_NAME);
//            if(partyName == null || partyName.isBlank()) {
//                System.err.println("missing field partyName");
//                return;
//
//        }
//        String votes = electionData.get(VALID_VOTES);
//        //the fallback and then the check
//            if (votes == null || votes.isBlank()) {
//                System.err.println("missing field votes");
//                return;
//        }
//
//        //here only the check, because no other key
//        String seats = electionData.get(NUMBER_OF_SEATS);
//        if(seats==null || seats.isBlank()) {
//            System.out.println("missing field seats");
//            return;
//        }
//        PartyVotes partyVotes = new PartyVotes(electionData.get());
//        election.getPartyVotesList().add(partyVotes);
//
//    private Integer parseVotesStrict(String s) {
//        if (s == null) return null;
//        String t = s.trim();
//        if (!t.matches("\\d+")) return null;
//        return Integer.valueOf(t);
//    }
    }
    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("National candidate result: %s\n", electionData);
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        throw new IllegalStateException("There is no implementation on purpose.");
    }
}
