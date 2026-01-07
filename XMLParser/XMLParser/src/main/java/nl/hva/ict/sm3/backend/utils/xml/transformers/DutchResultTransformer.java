package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Result;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchResultTransformer implements VotesTransformer, TagAndAttributeNames {
    private final Election election;
    private String partyName;
    private String partyId;
    private static final Logger log = LogManager.getLogger(DutchResultTransformer.class);

    /**
     * Creates a new transformer for handling the votes at the results. It expects an instance of
     * Election that can be used for storing the results. The results contain either which party has candidates who
     * have been elected or the candidates who are elected.
     *
     * @param election the election in which the votes wil be stored.
     */
    public DutchResultTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        // keep the partyName and partyId for a sec
        partyName = electionData.get(REGISTERED_NAME);
        partyId = electionData.get(AFFILIATION_IDENTIFIER_ID);

        log.debug("Party Registered: {} (ID={})", partyName, partyId);
    }
    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        // Read fields from the parsed XML.

        String candidateId = electionData.get(CANDIDATE_IDENTIFIER_SHORT_CODE);

        String firstName = electionData.get(FIRST_NAME);
        String lastName = electionData.get(LAST_NAME);
        String localityName = electionData.get(LOCALITY_NAME);
        if (partyName == null) {
            log.warn("Candidate {} {} is without party", firstName, lastName);
            return;
        }

        Result result = new Result(partyName, firstName, lastName, localityName, candidateId, partyId, election);
        election.getResult().add(result);

        log.debug("Add Candidate: {} {} ({}) - Party: {}",
                firstName, lastName, localityName, partyName);

    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        throw new IllegalStateException("There is no implementation on purpose.");
    }
}
