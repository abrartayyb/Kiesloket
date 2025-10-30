package nl.hva.ict.sm3.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import nl.hva.ict.sm3.backend.model.MunicipalityVotes;

public interface MunicipalityVotesRepository extends JpaRepository<MunicipalityVotes,Long> {
}
