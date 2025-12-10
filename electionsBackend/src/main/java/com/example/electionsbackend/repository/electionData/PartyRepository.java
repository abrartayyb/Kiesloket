package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.Party;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartyRepository extends JpaRepository<Long, Party> {
}
