package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.PartyVotes;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;

import java.util.Map;

import static nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames.*;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchResultTransformer implements VotesTransformer {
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

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        if(!aggregated) return;
        String partyName = electionData.get(REGISTERED_APPELLATION);
        if(partyName == null || partyName.isBlank()) {
            partyName = electionData.get(REGISTERED_NAME);
        }
        String votes = electionData.get(COUNT);
        String seats = electionData.get(NUMBER_OF_SEATS);


        if(partyName==null || votes==null || seats==null) return;

        PartyVotes partyVotes = new PartyVotes(partyName, votes, seats);
        election.getPartyVotesList().add(partyVotes);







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
