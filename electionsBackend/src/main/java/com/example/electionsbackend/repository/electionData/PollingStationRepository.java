package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.PollingStationCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollingStationRepository extends JpaRepository<Long, PollingStationCandidateVotes> {
}
