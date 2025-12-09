package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.*;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.Optional;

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
     *
     * @param election the election in which the votes wil be stored.
     */
    public DutchMunicipalityVotesTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {

        String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-Id");
        var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
        long votes = Long.parseLong(votesStr);
//        if(aggregated) {
//            log.debug("do not show this={}",
//                    electionData.get(AFFILIATION_IDENTIFIER_ID));
//            return;
//        }

        long unitId = Long.parseLong(authorityId);
        String RegisteredName = electionData.get(REGISTERED_NAME);

        Party partyObj = election.getParty().stream()
                .filter(p -> p.getName().equals(electionData.get(REGISTERED_NAME)))
                .findFirst()
                .orElse(null);

        if (partyObj == null) {
            log.warn("Party not found: {}. Skipping vote registration.", RegisteredName);
            return;
        }

        Municipality municipalityObj = election.getMunicipality().stream()
                .filter(m -> m.getRegionNumber() == unitId)
                .findFirst()
                .orElse(null);

        if (municipalityObj == null) {
            log.warn("Municipality with regionNumber {} not found in election {}. Skipping vote registration.",
                    unitId, election.getId());
            return;
        }


        if (aggregated) {
            Optional<MunicipalityPartyVotes> existingEntry = election.getMunicipalityPartyVotes().stream()
                    .filter(v -> v.getParty().equals(partyObj) && v.getMunicipality().equals(municipalityObj))
                    .findFirst();

            if (existingEntry.isPresent()) {
                MunicipalityPartyVotes entry = existingEntry.get();
                entry.setVotes(entry.getVotes() + votes);
            } else {
                MunicipalityPartyVotes newEntry = new MunicipalityPartyVotes(partyObj, municipalityObj, votes);
                election.addMunicipalityPartyVotes(newEntry);
            }

        } else {
            String pollingStation = electionData.get(TagAndAttributeNames.REPORTING_UNIT_IDENTIFIER + "-Id");

            PollingStationPartyVotes votesEntry = new PollingStationPartyVotes(partyObj, municipalityObj, votes, pollingStation);
            election.addPollingStationPartyVotes(votesEntry);

        }
    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        {


            String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-Id");
            var votesStr = electionData.get(TagAndAttributeNames.VALID_VOTES);
            long votes = Long.parseLong(votesStr);
            if (aggregated) {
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
                    .orElse(null);

            if (municipalityObj == null) {
                log.warn("Municipality with regionNumber {} not found in election {}. Skipping candidate vote registration.",
                        unitId, election.getId());
                return;
            }

            String candidate = electionData.get(CANDIDATE_IDENTIFIER_ID);

            String pollingStation = electionData.get(TagAndAttributeNames.REPORTING_UNIT_IDENTIFIER + "-Id");

            PollingStationCandidateVotes votesEntry = new PollingStationCandidateVotes(votes, municipalityObj, candidate, pollingStation);
            election.addPollingStationCandidateVotes(votesEntry);

        }
    }


    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        System.out.printf("%s meta data: %s\n", aggregated ? "Municipality" : "Polling station", electionData);
    }

}
