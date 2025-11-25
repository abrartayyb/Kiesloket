package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.NationalVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NationalVotesRepository extends JpaRepository<NationalVotes, Long> {
}
