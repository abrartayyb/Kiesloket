package nl.hva.ict.sm3.backend.utils.xml.transformers;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import nl.hva.ict.sm3.backend.model.Constituency;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Municipality;
import nl.hva.ict.sm3.backend.model.MunicipalityCandidateVotes;
import nl.hva.ict.sm3.backend.model.MunicipalityPartyVotes;
import nl.hva.ict.sm3.backend.model.National;
import nl.hva.ict.sm3.backend.model.Party;
import nl.hva.ict.sm3.backend.model.PollingStationCandidateVotes;
import nl.hva.ict.sm3.backend.model.PollingStationPartyVotes;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;

/**
 * Transformer for handling municipality-level votes for Dutch elections.
 * Processes both aggregated municipality votes and individual polling station
 * votes.
 */
public class DutchMunicipalityVotesTransformer implements VotesTransformer, TagAndAttributeNames {
    private static final Logger log = LogManager.getLogger(DutchMunicipalityVotesTransformer.class);
    private static final String NETHERLANDS = "Nederland";

    private final Election election;

    public DutchMunicipalityVotesTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-" + ID);
        if (isNullOrEmpty(authorityId)) {
            log.warn("Missing authority identifier. Skipping party vote registration.");
            return;
        }

        long votes = parseVotes(electionData.get(VALID_VOTES));
        if (votes < 0)
            return;

        String partyName = electionData.get(REGISTERED_NAME);
        if (isNullOrEmpty(partyName)) {
            log.warn("Missing party name. Skipping party vote registration.");
            return;
        }

        Party party = findParty(partyName);
        if (party == null) {
            log.warn("Party not found: {}. Skipping party vote registration.", partyName);
            return;
        }

        Municipality municipality = resolveMunicipality(authorityId, electionData);
        if (municipality == null) {
            log.warn("Municipality could not be resolved for authorityId '{}'. Skipping.", authorityId);
            return;
        }

        if (aggregated) {
            registerAggregatedPartyVotes(party, municipality, votes);
        } else {
            registerPollingStationPartyVotes(party, municipality, votes, electionData);
        }
    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        log.info("=== registerCandidateVotes called - aggregated: {} ===", aggregated);

        String authorityId = electionData.get(AUTHORITY_IDENTIFIER + "-" + ID);
        if (isNullOrEmpty(authorityId)) {
            log.warn("Missing authority identifier. Skipping candidate vote registration.");
            return;
        }

        long votes = parseVotes(electionData.get(VALID_VOTES));
        if (votes < 0)
            return;

        String candidateId = electionData.get(CANDIDATE_IDENTIFIER_ID);
        if (isNullOrEmpty(candidateId)) {
            log.warn("Missing candidate identifier. Skipping candidate vote registration.");
            return;
        }

        Municipality municipality = resolveMunicipality(authorityId, electionData);
        if (municipality == null) {
            log.warn("Municipality could not be resolved for authorityId '{}'. Skipping.", authorityId);
            return;
        }

        if (aggregated) {
            registerAggregatedCandidateVotes(candidateId, municipality, votes);
        } else {
            registerPollingStationCandidateVotes(candidateId, municipality, votes, electionData);
        }
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        log.debug("{} metadata: {}", aggregated ? "Municipality" : "Polling station", electionData);
    }

    private Municipality resolveMunicipality(String authorityId, Map<String, String> electionData) {
        Long regionNumber = parseRegionNumber(authorityId);
        String authorityName = electionData.get(AUTHORITY_IDENTIFIER);
        String contestName = electionData.get(CONTEST_NAME);

        logMunicipalityLookup(regionNumber, authorityId);

        Municipality municipality = findMunicipalityByRegionNumber(regionNumber);
        if (municipality == null) {
            municipality = findMunicipalityByName(authorityName, contestName);
        }
        if (municipality == null) {
            municipality = createMunicipalityIfPossible(authorityName, contestName, regionNumber, electionData);
        }

        return municipality;
    }

    private Party findParty(String partyName) {
        return election.getParty().stream()
                .filter(p -> p.getName().equals(partyName))
                .findFirst()
                .orElse(null);
    }

    private Municipality findMunicipalityByRegionNumber(Long regionNumber) {
        if (regionNumber == null)
            return null;

        log.info("Looking for municipality with regionNumber: {}", regionNumber);
        return election.getMunicipality().stream()
                .filter(m -> m.getRegionNumber() == regionNumber)
                .findFirst()
                .orElse(null);
    }

    private Municipality findMunicipalityByName(String authorityName, String contestName) {
        if (isNullOrEmpty(authorityName))
            return null;

        log.info("Region number lookup failed, trying name-based lookup for municipality '{}' (contest='{}').",
                authorityName, contestName);
        return election.getMunicipality().stream()
                .filter(m -> authorityName.equals(m.getName()))
                .findFirst()
                .orElse(null);
    }

    private Municipality createMunicipalityIfPossible(String authorityName, String contestName,
                                                      Long regionNumber, Map<String, String> electionData) {
        if (isNullOrEmpty(authorityName) || isNullOrEmpty(contestName)) {
            return null;
        }

        Constituency constituency = findOrCreateConstituency(contestName, electionData);
        long municipalityRegionNumber = regionNumber != null ? regionNumber : 0L;

        log.info("Creating new municipality '{}' (regionNumber={}) under constituency '{}'.",
                authorityName, municipalityRegionNumber, contestName);

        Municipality municipality = new Municipality(authorityName, constituency, municipalityRegionNumber);
        municipality.setElection(election);
        constituency.addMunicipality(municipality);
        election.addMunicipality(municipality);

        return municipality;
    }

    private Constituency findOrCreateConstituency(String contestName, Map<String, String> electionData) {
        Constituency constituency = election.getConstituency().stream()
                .filter(c -> contestName.equals(c.getName()))
                .findFirst()
                .orElse(null);

        if (constituency == null) {
            constituency = createConstituency(contestName, electionData);
        }

        return constituency;
    }

    private Constituency createConstituency(String contestName, Map<String, String> electionData) {
        long regionNumber = parseConstituencyRegionNumber(electionData);

        National national = election.getNational();
        if (national == null) {
            national = new National(NETHERLANDS);
            national.setElection(election);
            election.setNational(national);
        }

        Constituency constituency = new Constituency(contestName, regionNumber);
        constituency.setElection(election);
        national.addConstituency(constituency);
        election.addConstituency(constituency);

        log.info("Created new constituency '{}' (regionNumber={}).", contestName, regionNumber);
        return constituency;
    }

    private void registerAggregatedPartyVotes(Party party, Municipality municipality, long votes) {
        MunicipalityPartyVotes existingEntry = election.getMunicipalityPartyVotes().stream()
                .filter(v -> v.getParty() == party && v.getMunicipality() == municipality)
                .findFirst()
                .orElse(null);

        if (existingEntry != null) {
            existingEntry.setVotes(existingEntry.getVotes() + votes);
            log.debug("Updated municipality party votes: {} total for party '{}' in '{}'",
                    existingEntry.getVotes(), party.getName(), municipality.getName());
        } else {
            MunicipalityPartyVotes newEntry = new MunicipalityPartyVotes(party, municipality, votes);
            election.addMunicipalityPartyVotes(newEntry);
            log.debug("Added new municipality party votes: {} for party '{}' in '{}'",
                    votes, party.getName(), municipality.getName());
        }
    }

    private void registerPollingStationPartyVotes(Party party, Municipality municipality,
                                                  long votes, Map<String, String> electionData) {
        String pollingStationId = electionData.get(REPORTING_UNIT_IDENTIFIER + "-" + ID);
        if (isNullOrEmpty(pollingStationId)) {
            log.warn("Missing polling station identifier. Skipping.");
            return;
        }

        PollingStationPartyVotes pollingVote = new PollingStationPartyVotes(party, municipality, votes,
                pollingStationId);
        election.addPollingStationPartyVotes(pollingVote);
        log.debug("Added polling station party votes: {} for party '{}' at station '{}' in '{}'",
                votes, party.getName(), pollingStationId, municipality.getName());
    }

    private void registerAggregatedCandidateVotes(String candidateId, Municipality municipality, long votes) {
        MunicipalityCandidateVotes existingEntry = election.getMunicipalityCandidateVotes().stream()
                .filter(v -> v.getCandidateId().equals(candidateId) && v.getMunicipality() == municipality)
                .findFirst()
                .orElse(null);

        if (existingEntry != null) {
            existingEntry.setVotes(existingEntry.getVotes() + votes);
            log.debug("Updated municipality candidate votes: {} total for candidate '{}' in '{}'",
                    existingEntry.getVotes(), candidateId, municipality.getName());
        } else {
            MunicipalityCandidateVotes newEntry = new MunicipalityCandidateVotes(votes, municipality, candidateId, "");
            election.addMunicipalityCandidateVotes(newEntry);
            log.debug("Added new municipality candidate votes: {} for candidate '{}' in '{}'",
                    votes, candidateId, municipality.getName());
        }
    }

    private void registerPollingStationCandidateVotes(String candidateId, Municipality municipality,
                                                      long votes, Map<String, String> electionData) {
        String pollingStationId = electionData.get(REPORTING_UNIT_IDENTIFIER + "-" + ID);
        if (isNullOrEmpty(pollingStationId)) {
            log.warn("Missing polling station identifier. Skipping.");
            return;
        }

        PollingStationCandidateVotes pollingVote = new PollingStationCandidateVotes(votes, municipality, candidateId,
                pollingStationId);
        election.addPollingStationCandidateVotes(pollingVote);
        log.debug("Added polling station candidate votes: {} for candidate '{}' at station '{}' in '{}'",
                votes, candidateId, pollingStationId, municipality.getName());
    }

    private Long parseRegionNumber(String authorityId) {
        try {
            return Long.valueOf(authorityId);
        } catch (NumberFormatException ex) {
            log.debug("Authority identifier '{}' is not numeric.", authorityId);
            return null;
        }
    }

    private long parseConstituencyRegionNumber(Map<String, String> electionData) {
        String contestIdStr = electionData.get(CONTEST_IDENTIFIER + "-" + ID);
        if (contestIdStr != null) {
            try {
                return Long.parseLong(contestIdStr);
            } catch (NumberFormatException ex) {
                log.debug("ContestIdentifier-Id '{}' is not numeric, using 0.", contestIdStr);
            }
        }
        return 0L;
    }

    private long parseVotes(String votesStr) {
        if (isNullOrEmpty(votesStr)) {
            log.warn("Missing valid votes value. Skipping.");
            return -1;
        }

        try {
            return Long.parseLong(votesStr);
        } catch (NumberFormatException ex) {
            log.warn("Invalid votes value '{}'. Skipping.", votesStr);
            return -1;
        }
    }

    private void logMunicipalityLookup(Long regionNumber, String authorityId) {
        log.info("Total municipalities in election: {}", election.getMunicipality().size());
        log.info("Available municipalities: {}", election.getMunicipality().stream()
                .map(m -> String.format("%s (regionNumber: %d)", m.getName(), m.getRegionNumber()))
                .toList());
        if (regionNumber != null) {
            log.info("Looking for municipality with regionNumber: {} (parsed from: {})", regionNumber, authorityId);
        }
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }
}