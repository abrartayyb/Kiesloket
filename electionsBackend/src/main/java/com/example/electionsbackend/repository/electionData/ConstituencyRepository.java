package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConstituencyRepository extends JpaRepository<Long, ConstituencyVotes> {
}
