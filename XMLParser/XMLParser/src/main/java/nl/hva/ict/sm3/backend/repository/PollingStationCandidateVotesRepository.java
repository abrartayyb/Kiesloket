package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.PollingStationCandidateVotes;
import nl.hva.ict.sm3.backend.model.PollingStationPartyVotes;
import nl.hva.ict.sm3.backend.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollingStationCandidateVotesRepository extends JpaRepository<PollingStationCandidateVotes, Long> {
}
