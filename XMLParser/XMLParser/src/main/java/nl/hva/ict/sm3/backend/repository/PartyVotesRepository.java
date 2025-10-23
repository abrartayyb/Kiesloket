package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class PartyVotesRepository implements JpaRepository<Result, Long> {
    abstract boolean existsByPartyName(
            String partyName, String firstName, String lastName, String localityName
    );
}
