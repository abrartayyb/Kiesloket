package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.Election;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectionRepository extends JpaRepository<Election,String> {

}
