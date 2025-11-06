package nl.hva.ict.sm3.backend.service.implementation;

import nl.hva.ict.sm3.backend.service.serviceInterface.NationalVotesServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;

import nl.hva.ict.sm3.backend.repository.NationalVotesRepository;
import nl.hva.ict.sm3.backend.model.NationalVotes;
import nl.hva.ict.sm3.backend.Dto.record.NationalVotesRecord;

@Service
public class NationalVotesServiceImplementation implements NationalVotesServiceInterface {
    private final NationalVotesRepository nationalVotesRepository;

    public NationalVotesServiceImplementation(NationalVotesRepository nationalVotesRepository) {
        this.nationalVotesRepository = nationalVotesRepository;
    }

    @Override
    public List<NationalVotesRecord> getNationalVotes(String electionId) {
        return null;
    }

    @Override
    public boolean addNationalVotes(String electionId) {
        return false;
    }
}
