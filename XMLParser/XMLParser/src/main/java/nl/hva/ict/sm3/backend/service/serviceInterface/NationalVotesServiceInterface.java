package nl.hva.ict.sm3.backend.service.serviceInterface;

import nl.hva.ict.sm3.backend.Dto.record.NationalVotesRecord;

import java.util.List;

public interface NationalVotesServiceInterface {
    /**
     * Returns a list of national votes
     * @param electionId
     * @return a list of national votes for that specific election ID
     */
    List<NationalVotesRecord> getNationalVotes(String electionId);

    /**
     * Adds a list of national votes to the database
     * @param electionId
     * @return succes of the saving of the data
     */
    boolean addNationalVotes(String electionId);
}
