package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchConstituencyVotesTransformer implements VotesTransformer, TagAndAttributeNames {
    private final Election election;
    private static final Logger log = LogManager.getLogger(DutchConstituencyVotesTransformer.class);
    /**
     * Creates a new transformer for handling the votes at the constituency level. It expects an instance of
     * Election that can be used for storing the results.
     * @param election the election in which the votes wil be stored.
     */
    public DutchConstituencyVotesTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        if(aggregated) {
            System.out.println("============");
            log.debug("do not show this={}",
                    electionData.get(AFFILIATION_IDENTIFIER_ID));
            String registeredName = electionData.get(REGISTERED_NAME);
//            String partyId = electionData.get(AFFILIATION_IDENTIFIER_ID);
            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
            System.out.println("Constituency data: " + electionData);
//            System.out.println("votes: " + votesStr);
            long votes = Long.parseLong(votesStr);
//        String municipality = electionData.get(CONTEST_NAME);
//        var theTotalVotes = electionData.get(TagAndAttributeNames.TOTAL_COUNTED);
//            System.out.printf("=====================");
//        long totalVotes = Long.parseLong(theTotalVotes);
            ConstituencyVotes constituencyVotes = new ConstituencyVotes(registeredName, votes);
//        System.err.println(constituencyVotes+"here");
            election.getConstituencyVotes().add(constituencyVotes);

            if (votes < 0) {

                log.error("there are no votes", votes);
            }


        }

    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("%s candidate votes: %s\n", aggregated ? "Constituency" : "Municipality", electionData);
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
//        String registeredName = electionData.get(REGISTERED_NAME);
////        String partyId = electionData.get(AFFILIATION_IDENTIFIER_ID);
//        var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
//        System.out.print("votes: " + votesStr);
//        long votes = Long.parseLong(votesStr);
//        var theTotalVotes = electionData.get(TagAndAttributeNames.TOTAL_COUNTED);
//        System.out.printf("total votes: %d\n", theTotalVotes);
//        int totalVotes = Integer.parseInt(theTotalVotes);
//        ConstituencyVotes constituencyVotes = new ConstituencyVotes(totalVotes);
//        election.getConstituencyVotes().add(constituencyVotes);
    }
}
