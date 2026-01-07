package nl.hva.ict.sm3.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import nl.hva.ict.sm3.backend.model.Constituency;

public interface ConstituencyRepository extends JpaRepository<Constituency, String> {
}