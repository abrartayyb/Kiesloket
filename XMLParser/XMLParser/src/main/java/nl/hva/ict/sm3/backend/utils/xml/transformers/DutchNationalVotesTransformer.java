package nl.hva.ict.sm3.backend.utils.xml.transformers;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.NationalVotes;
import nl.hva.ict.sm3.backend.model.Party;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;

/**
 * Transformer for handling votes at the national level.
 * Processes aggregated party and candidate votes from the national totals file.
 */
public class DutchNationalVotesTransformer implements VotesTransformer, TagAndAttributeNames {
    private final Election election;
    private static final Logger log = LogManager.getLogger(DutchNationalVotesTransformer.class);

    // Track the current party context for associating candidates with their party
    private Party currentParty = null;

    /**
     * Creates a new transformer for handling the votes at the national level. It
     * expects an instance of
     * Election that can be used for storing the results.
     *
     * @param election the election in which the votes wil be stored.
     */
    public DutchNationalVotesTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        // Only process aggregated (national level) results
        if (aggregated) {
            try {
                // Extract party information to track context for subsequent candidate votes
                String registeredAppellation = electionData.get(REGISTERED_APPELLATION);
                String affiliationIdStr = electionData.get(AFFILIATION_IDENTIFIER_ID);

                log.info("=== Processing party votes: name='{}', affiliationId='{}'", 
                        registeredAppellation, affiliationIdStr);
                log.info("=== Election has {} parties registered", election.getParty().size());
                
                // Debug: log all parties in election
                election.getParty().forEach(p -> 
                    log.info("===   Party: name='{}', affiliationId={}", p.getName(), p.getAffiliationId())
                );

                // Try to find party by affiliation ID first (more reliable)
                if (affiliationIdStr != null && !affiliationIdStr.isEmpty()) {
                    try {
                        long affId = Long.parseLong(affiliationIdStr);
                        currentParty = election.getParty().stream()
                                .filter(p -> p.getAffiliationId() == affId)
                                .findFirst()
                                .orElse(null);
                        
                        if (currentParty != null) {
                            log.info("✓ Found party by affiliation ID {}: '{}' (affiliationId={})", 
                                    affId, currentParty.getName(), currentParty.getAffiliationId());
                        } else {
                            log.warn("✗ Party not found by affiliation ID: {}. Trying by name.", affId);
                        }
                    } catch (NumberFormatException e) {
                        log.warn("Invalid affiliation ID format: {}", affiliationIdStr);
                    }
                }
                
                // Fall back to name matching if not found by ID
                if (currentParty == null && registeredAppellation != null) {
                    currentParty = election.getParty().stream()
                            .filter(p -> p.getName().equals(registeredAppellation))
                            .findFirst()
                            .orElse(null);
                    
                    if (currentParty == null) {
                        log.warn("✗ Party not found by name: '{}'. Candidate votes for this party will have no party association.",
                                registeredAppellation);
                    } else {
                        log.info("✓ Found party by name: '{}' (affiliationId={})", 
                                registeredAppellation, currentParty.getAffiliationId());
                    }
                }
                
                // Note: We don't save party-level aggregates separately.
                // Only candidate votes (with party association) are saved.
            } catch (RuntimeException e) {
                log.error("Error processing party context: {}", e.getMessage());
            }
        }
    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        // Only process aggregated (national level) results
        if (aggregated) {
            try {
                // Extract candidate information
                String candidateShortCode = electionData.get(CANDIDATE_IDENTIFIER_SHORT_CODE);
                String candidateId = electionData.get(CANDIDATE_IDENTIFIER_ID);

                if (candidateShortCode == null && candidateId == null) {
                    log.warn("Candidate vote without candidate identifier. Skipping.");
                    return;
                }

                // Extract vote count
                String votesStr = electionData.get(VALID_VOTES);
                if (votesStr == null) {
                    log.warn("Candidate vote without valid votes count. Skipping.");
                    return;
                }

                long votes = Long.parseLong(votesStr);

                // Validate votes
                if (votes < 0) {
                    log.error("Negative vote count detected for candidate: {}", votes);
                    return;
                }

                // Use the database ID from party context (not affiliationId)
                Long partyIdFromContext = null;
                if (currentParty != null) {
                    long dbId = currentParty.getId();
                    if (dbId != 0) {
                        partyIdFromContext = dbId;
                        log.info(">>> Setting partyId={} (database ID) for candidate {} (party: {}, affiliationId={})", 
                                partyIdFromContext,
                                candidateShortCode != null ? candidateShortCode : candidateId,
                                currentParty.getName(),
                                currentParty.getAffiliationId());
                    } else {
                        log.warn(">>> Current party '{}' has database id=0 (not persisted yet)", currentParty.getName());
                    }
                } else {
                    log.warn(">>> No currentParty set for candidate {}",
                            candidateShortCode != null ? candidateShortCode : candidateId);
                }
                
                if (partyIdFromContext == null) {
                    log.warn("Candidate {} has no party ID. Saving without party association.",
                            candidateShortCode != null ? candidateShortCode : candidateId);
                }

                // Create national votes entry for candidate with party association
                NationalVotes nationalVotes = new NationalVotes();
                nationalVotes.setElection(election);
                nationalVotes.setPartyId(partyIdFromContext); // Store database Party ID
                nationalVotes.setTotalVotes(votes);
                nationalVotes.setCandidateId(candidateShortCode != null ? candidateShortCode : candidateId);

                // Add to election
                election.addNationalVotes(nationalVotes);

                log.debug("Registered national candidate votes: candidate={}, party={}, votes={}",
                        candidateShortCode != null ? candidateShortCode : candidateId,
                        currentParty != null ? currentParty.getName() : "N/A",
                        votes);

            } catch (NumberFormatException e) {
                log.error("Invalid vote count format in national candidate votes: {}", electionData.get(VALID_VOTES));
            } catch (RuntimeException e) {
                log.error("Error registering national candidate votes: {}", e.getMessage());
            }
        } else {
            log.debug("Non-aggregated candidate votes: {}", electionData);
        }
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        // Process metadata and extract rejected votes
        if (aggregated) {
            log.debug("National metadata: {}", electionData);

            // Extract useful metadata
            String totalCounted = electionData.get(TOTAL_COUNTED);

            if (totalCounted != null) {
                log.info("National total counted: {}", totalCounted);
            }

            // Process rejected votes - they are stored with keys like
            // "RejectedVotes-ongeldig", "RejectedVotes-blanco"
            electionData.entrySet().stream()
                    .filter(entry -> entry.getKey().startsWith("RejectedVotes-"))
                    .forEach(entry -> {
                        try {
                            String reasonCode = entry.getKey().substring("RejectedVotes-".length());
                            long rejectedVotes = Long.parseLong(entry.getValue());

                            if (rejectedVotes < 0) {
                                log.error("Negative rejected vote count detected: {} for reason: {}", rejectedVotes,
                                        reasonCode);
                                return;
                            }

                            // Create national votes entry for rejected votes (without party association)
                            NationalVotes nationalVotes = new NationalVotes();
                            nationalVotes.setElection(election);
                            nationalVotes.setPartyId(null); // No party for rejected votes
                            nationalVotes.setTotalVotes(rejectedVotes);
                            nationalVotes.setRejectedReason(reasonCode);
                            nationalVotes.setCandidateId(null);

                            // Add to election
                            election.addNationalVotes(nationalVotes);

                            log.debug("Registered national rejected votes: reason={}, votes={}", reasonCode,
                                    rejectedVotes);
                        } catch (NumberFormatException e) {
                            log.error("Invalid rejected vote count format: {}", entry.getValue());
                        }
                    });

            // Process uncounted votes - they are stored similarly with keys like
            // \"UncountedVotes-<reasonCode>\"
            electionData.entrySet().stream()
                    .filter(entry -> entry.getKey().startsWith("UncountedVotes-"))
                    .forEach(entry -> {
                        try {
                            String reasonCode = entry.getKey().substring("UncountedVotes-".length());
                            long uncountedVotes = Long.parseLong(entry.getValue());

                            if (uncountedVotes < 0) {
                                log.error("Negative uncounted vote count detected: {} for reason: {}", uncountedVotes,
                                        reasonCode);
                                return;
                            }

                            // Create national votes entry for uncounted votes (without party association)
                            NationalVotes nationalVotes = new NationalVotes();
                            nationalVotes.setElection(election);
                            nationalVotes.setPartyId(null); // No party for uncounted votes
                            nationalVotes.setTotalVotes(uncountedVotes);
                            nationalVotes.setUncountedReason(reasonCode);
                            nationalVotes.setCandidateId(null);

                            // Add to election
                            election.addNationalVotes(nationalVotes);

                            log.debug("Registered national uncounted votes: reason={}, votes={}", reasonCode,
                                    uncountedVotes);
                        } catch (NumberFormatException e) {
                            log.error("Invalid uncounted vote count format: {}", entry.getValue());
                        }
                    });
        } else {
            log.debug("Constituency metadata: {}", electionData);
        }
    }
}
