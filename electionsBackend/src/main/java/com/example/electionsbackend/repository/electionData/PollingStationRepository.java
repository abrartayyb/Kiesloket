package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.PollingStationPartyVotes;
import nl.hva.ict.sm3.backend.model.PollingStationCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PollingStationRepository extends JpaRepository<Long, PollingStationCandidateVotes> {
    List<PollingStationPartyVotes> findByElectionId(String electionId);
}
