package nl.hva.ict.sm3.backend.service.implementation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import nl.hva.ict.sm3.backend.Dto.record.NationalVotesRecord;
import nl.hva.ict.sm3.backend.model.NationalVotes;
import nl.hva.ict.sm3.backend.repository.NationalVotesRepository;
import nl.hva.ict.sm3.backend.service.serviceInterface.NationalVotesServiceInterface;

@Service
public class NationalVotesServiceImplementation implements NationalVotesServiceInterface {
    private final NationalVotesRepository nationalVotesRepository;

    public NationalVotesServiceImplementation(NationalVotesRepository nationalVotesRepository) {
        this.nationalVotesRepository = nationalVotesRepository;
    }

    /**
     * Returns all national votes from the database
     */
    @Override
    public List<NationalVotesRecord> getNationalVotes(String electionId) {
        List<NationalVotes> entities = nationalVotesRepository.findAllByElection_Id(electionId);
        List<NationalVotesRecord> records = new ArrayList<>();

        for (NationalVotes vote : entities) {
            records.add(new NationalVotesRecord(
                    vote.getId(),
                    vote.getAffiliationId() != null ? vote.getAffiliationId().getName() : null,
                    vote.getAffiliationId() != null ? vote.getAffiliationId().getId() : null,
                    vote.getRejectedReason(),
                    vote.getUncountedReason(),
                    vote.getCandidateId(),
                    vote.getTotalVotes(),
                    vote.getElection() != null ? vote.getElection().getId() : null
            ));
        }
        return records;
    }

    /**
     * Uses NationalVotesTransformer to parse votes and adds them to the database
     * Note: The actual parsing and adding is done by DutchNationalVotesTransformer
     * during the XML parsing process in DutchElectionService
     */
    @Override
    public boolean addNationalVotes(String electionId) {
        return true;
    }

    /**
     * Get national party votes only (excluding candidate votes)
     *
     * @param electionId the election ID
     * @return list of party votes at national level
     */
    public List<NationalVotesRecord> getPartyVotes(String electionId) {
        List<NationalVotes> entities = nationalVotesRepository.findAllByElection_Id(electionId);
        List<NationalVotesRecord> records = new ArrayList<>();

        for (NationalVotes vote : entities) {
            // Only include votes without a candidate ID (party-level votes)
            if (vote.getCandidateId() == null || vote.getCandidateId().isEmpty()) {
                records.add(new NationalVotesRecord(
                        vote.getId(),
                        vote.getAffiliationId() != null ? vote.getAffiliationId().getName() : null,
                        vote.getAffiliationId() != null ? vote.getAffiliationId().getId() : null,
                        vote.getRejectedReason(),
                        vote.getUncountedReason(),
                        vote.getCandidateId(),
                        vote.getTotalVotes(),
                        vote.getElection() != null ? vote.getElection().getId() : null
                ));
            }
        }
        return records;
    }

    /**
     * Get national candidate votes only
     *
     * @param electionId the election ID
     * @return list of candidate votes at national level
     */
    public List<NationalVotesRecord> getCandidateVotes(String electionId) {
        List<NationalVotes> entities = nationalVotesRepository.findAllByElection_Id(electionId);
        List<NationalVotesRecord> records = new ArrayList<>();

        for (NationalVotes vote : entities) {
            // Only include votes with a candidate ID
            if (vote.getCandidateId() != null && !vote.getCandidateId().isEmpty()) {
                records.add(new NationalVotesRecord(
                        vote.getId(),
                        vote.getAffiliationId() != null ? vote.getAffiliationId().getName() : null,
                        vote.getAffiliationId() != null ? vote.getAffiliationId().getId() : null,
                        vote.getRejectedReason(),
                        vote.getUncountedReason(),
                        vote.getCandidateId(),
                        vote.getTotalVotes(),
                        vote.getElection() != null ? vote.getElection().getId() : null
                ));
            }
        }
        return records;
    }

    /**
     * Get total votes for a specific party at national level
     *
     * @param electionId the election ID
     * @param partyName  the party name
     * @return total votes for the party (party votes + all candidate votes)
     */
    public long getTotalVotesForParty(String electionId, String partyName) {
        List<NationalVotes> entities = nationalVotesRepository.findAllByElection_Id(electionId);
        long total = 0;

        for (NationalVotes vote : entities) {
            if (vote.getAffiliationId() != null && vote.getAffiliationId().getName().equals(partyName)) {
                if (vote.getTotalVotes() != null) {
                    total += vote.getTotalVotes();
                }
            }
        }
        return total;
    }
}
