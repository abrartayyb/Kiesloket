package com.example.electionsbackend.repository.electionData;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.PollingStationCandidateVotes;

@Repository
public interface PollingStationCandidateRepository extends JpaRepository<PollingStationCandidateVotes, Long> {
    List<PollingStationCandidateVotes> findByElectionId(String electionId);
    List<PollingStationCandidateVotes> findByElectionIdAndId(String electionId, Long id);
    List<PollingStationCandidateVotes> findByElectionIdAndPollingStation(String electionId, String pollingStation);
}
