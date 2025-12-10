package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Party;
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
        // Only process aggregated (constituency level) results.
        if(aggregated) {
            log.debug("do not show this={}",
                    electionData.get(AFFILIATION_IDENTIFIER_ID));
            // Read fields from the parsed XML.
            String registeredName = electionData.get(REGISTERED_NAME);
            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
            System.out.println("Constituency data: " + electionData);
            // Convert vote count to number.
            int votes = Integer.parseInt(votesStr);
            String contestName = electionData.get(CONTEST_NAME);
            Party party = election.getParty().stream()
                    .filter(p -> p.getName().equals(registeredName))
                            .findFirst()
                            .orElse(null);
            if(party == null) {
                log.warn("party not found", registeredName);
                return;
            }
            ConstituencyVotes constituencyVotes = new ConstituencyVotes(party, votes, contestName);
            constituencyVotes.setElection(election); // back reference
            System.out.println("Constituency votes: " + election);
            election.addConstituencyVote(constituencyVotes);

            //votes should never be negative.
            if (votes < 0) {

                log.error(votes);
            }


        }

    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("%s candidate votes: %s\n", aggregated ? "Constituency" : "Municipality", electionData);
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {

    }
}
