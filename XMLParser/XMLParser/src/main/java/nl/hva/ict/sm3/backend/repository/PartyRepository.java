package nl.hva.ict.sm3.backend.repository;
import nl.hva.ict.sm3.backend.model.Party;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PartyRepository extends JpaRepository<Party, Long> {
}
