package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.*;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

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

        String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-Id");
        if(aggregated) {
            log.debug("do not show this={}",
                    electionData.get(AFFILIATION_IDENTIFIER_ID));
            return;
        }

        long unitId = Long.parseLong(authorityId);
        String RegisteredName = electionData.get(REGISTERED_NAME);

        Party partyObj = election.getParty().stream()
                .filter(p -> p.getName().equals(electionData.get(REGISTERED_NAME)))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Party not found"));

        Municipality municipalityObj = election.getMunicipality().stream()
                .filter(m -> m.getRegionNumber() == unitId)
                .findFirst()
                .orElseGet(() -> {
                    Municipality newM = new Municipality();
                    newM.setRegionNumber(unitId);
                    election.getMunicipality().add(newM);
                    return newM;
                });

        var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
    long votes = Long.parseLong(votesStr);

    String pollingStation = electionData.get(TagAndAttributeNames.REPORTING_UNIT_IDENTIFIER + "-Id");

        MunicipalityPartyVotes votesEntry = new MunicipalityPartyVotes(partyObj, municipalityObj, votes, pollingStation);
        election.getMunicipalityPartyVotes().add(votesEntry);

}

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        {


            String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-Id");
            if(aggregated) {
                log.debug("do not show this ={}",
                        electionData.get(CANDIDATE_IDENTIFIER_ID));
                return;
            }

            long unitId = Long.parseLong(authorityId);
//            String RegisteredName = electionData.get(REGISTERED_NAME);

//            Candidate candidateObj = election.getCandidate().stream()
//                    .filter(p -> p.getName().equals(electionData.get(REGISTERED_NAME)))
//                    .findFirst()
//                    .orElseThrow(() -> new RuntimeException("Party not found"));

            Municipality municipalityObj = election.getMunicipality().stream()
                    .filter(m -> m.getRegionNumber() == unitId)
                    .findFirst()
                    .orElseGet(() -> {
                        Municipality newM = new Municipality();
                        newM.setRegionNumber(unitId);
                        election.getMunicipality().add(newM);
                        return newM;
                    });

            String candidate = electionData.get(CANDIDATE_IDENTIFIER_ID);
            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
            long votes = Long.parseLong(votesStr);

            String pollingStation = electionData.get(TagAndAttributeNames.REPORTING_UNIT_IDENTIFIER + "-Id");

            MunicipalityCandidateVotes votesEntry = new MunicipalityCandidateVotes(votes, municipalityObj, candidate, pollingStation);
            election.getMunicipalityCandidateVotes().add(votesEntry);

        }
//            if(aggregated){
//                log.debug("Duplicate candidate entry found={}",
//                        electionData.get(AFFILIATION_IDENTIFIER_ID));
//                electionData.get(AFFILIATION_IDENTIFIER_ID);
//            }
//            String registeredName = electionData.get(REGISTERED_NAME);
//            String candidateId = electionData.get(CANDIDATE_IDENTIFIER_ID);
//            String municipality = electionData.get(CONTEST_NAME);
//            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
//            long votes = Long.parseLong(votesStr);
////            String partyId = electionData.getOrDefault(AFFILIATION_IDENTIFIER_ID, "");
//            System.out.println("Municipality raw data: " + electionData);
//            MunicipalityCandidateVotes municipalityCandidateVotes = new MunicipalityCandidateVotes(registeredName ,votes ,municipality, candidateId);
//            election.getMunicipalityCandidateVotes().add(municipalityCandidateVotes);
//
//        }


        }



    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("%s meta data: %s\n", aggregated ? "Municipality" : "Polling station", electionData);
    }

}
