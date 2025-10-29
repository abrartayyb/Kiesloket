package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Result;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.Logger;

import java.util.Map;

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
        String firstName = electionData.get(FIRST_NAME);
        String lastName = electionData.get(LAST_NAME);
        String localityName = electionData.get(LOCALITY_NAME);
//        String votesStr = Objects.requireNonNull(electionData.get(TagAndAttributeNames.VALID_VOTES), "no votes");
//        var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
//        System.out.print("votes: " + votesStr);
//        long votes = Long.parseLong(votesStr);
        Result result = new Result(partyName, firstName, lastName, localityName);
        election.getResult().add(result);

//        if (votes < 0) {
//
//            log.error("there are no votes", votes);
//        }

    }
    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        String partyName = electionData.get(REGISTERED_NAME);
        String firstName = electionData.get(FIRST_NAME);
        String lastName = electionData.get(LAST_NAME);
        String localityName = electionData.get(LOCALITY_NAME);
        Result result = new Result(partyName, firstName, lastName, localityName);
        election.getResult().add(result);
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        throw new IllegalStateException("There is no implementation on purpose.");
    }
}
