package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.MunicipalityVotes;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import static nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames.*;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchMunicipalityVotesTransformer implements VotesTransformer, TagAndAttributeNames {
    private final Election election;
    Logger log = LogManager.getLogger(DutchMunicipalityVotesTransformer.class);

    /**
     * Creates a new transformer for handling the votes at the municipality level. It expects an instance of
     * Election that can be used for storing the results.
     * @param election the election in which the votes wil be stored.
     */
    public DutchMunicipalityVotesTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
            String registeredName = electionData.get(REGISTERED_NAME);
            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
            long votes = Long.parseLong(votesStr);
            String partyId = electionData.getOrDefault(AFFILIATION_IDENTIFIER_ID, "");
            System.out.println("Municipality raw data: " + electionData);
            MunicipalityVotes municipalityVotes = new MunicipalityVotes(registeredName, votes);
            election.getMunicipalityVotes().add(municipalityVotes);


//            if (registeredName != null && votesStr != null) {
//                long votes = Long.parseLong(votesStr);
//                MunicipalityVotes municipalityVotes = new MunicipalityVotes(registeredName, partyId, votes);
//                election.getMunicipalityVotes().add(municipalityVotes);
//
//                String context = aggregated ? "Municipality" : "Polling station";
//                System.out.println("Municipality raw data: " + electionData);
//                System.out.printf("[%s] Registered %s: %d votes%n", context, registeredName, votes);
//            }
//        } catch (Exception e) {
//            log.error("Error registering party votes: {}", electionData, e);
//
    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
//        try {
//            String candidateId = electionData.get(CANDIDATE_IDENTIFIER_ID);
//            String votesStr = electionData.get(VALID_VOTES);
//
//            if (candidateId != null && votesStr != null) {
//                long votes = Long.parseLong(votesStr);
//                String context = aggregated ? "Municipality" : "Polling station";
//                System.out.printf("[%s] Candidate %s votes: %d%n", context, candidateId, votes);
//            }
//        } catch (Exception e) {
//            log.error("Error registering candidate votes: {}", electionData, e);
//        }
    }


    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("%s meta data: %s\n", aggregated ? "Municipality" : "Polling station", electionData);
    }

}
