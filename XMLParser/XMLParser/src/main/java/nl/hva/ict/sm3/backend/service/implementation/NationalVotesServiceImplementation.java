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
}
