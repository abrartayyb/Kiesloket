package nl.hva.ict.sm3.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nl.hva.ict.sm3.backend.model.NationalVotes;

@Repository
public interface NationalVotesRepository extends JpaRepository<NationalVotes, Long> {
    /**
     * Find all national votes for a specific election
     *
     * @param electionId the election ID
     * @return list of national votes for that election
     */
    List<NationalVotes> findAllByElection_Id(String electionId);
}
