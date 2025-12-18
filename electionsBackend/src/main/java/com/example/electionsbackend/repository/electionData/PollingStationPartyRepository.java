package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.PollingStationPartyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PollingStationPartyRepository extends JpaRepository<PollingStationPartyVotes, Long> {
    List<PollingStationPartyVotes> findByElectionId(String electionId);
}
