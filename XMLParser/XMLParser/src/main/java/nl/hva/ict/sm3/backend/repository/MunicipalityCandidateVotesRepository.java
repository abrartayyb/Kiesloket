package nl.hva.ict.sm3.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import nl.hva.ict.sm3.backend.model.MunicipalityCandidateVotes;

public interface MunicipalityCandidateVotesRepository extends JpaRepository<MunicipalityCandidateVotes, Long> {
}
