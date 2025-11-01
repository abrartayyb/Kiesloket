package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.Municipality;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MunicipalityRepository extends JpaRepository<Municipality,Long> {
}
