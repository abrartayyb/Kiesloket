package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ConstituencyVotesRepository extends JpaRepository<ConstituencyVotes,Long> {
}
