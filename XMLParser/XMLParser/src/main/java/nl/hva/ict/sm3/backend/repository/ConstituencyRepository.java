package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.Constituency;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConstituencyRepository extends JpaRepository<Constituency,String> {

}