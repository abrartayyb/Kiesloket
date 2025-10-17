package nl.hva.ict.sm3.backend.repository;

import nl.hva.ict.sm3.backend.model.PartyVotes;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class PartyVotesRepository implements JpaRepository<PartyVotes, String> {

}
