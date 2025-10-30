package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConstituencyVotesRepository extends JpaRepository<ConstituencyVotes, Long> {
//    List<ConstituencyVotes> findByElection_ExternalId(String externalId);
}
