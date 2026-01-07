package com.example.electionsbackend.repository.electionData;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.PollingStationPartyVotes;

@Repository
public interface PollingStationPartyRepository extends JpaRepository<PollingStationPartyVotes, Long> {
    List<PollingStationPartyVotes> findByElectionId(String electionId);
    List<PollingStationPartyVotes> findByElectionIdAndId(String electionId, Long id);
    List<PollingStationPartyVotes> findByElectionIdAndPollingStation(String electionId, String pollingStation);
    
    @Query("SELECT DISTINCT p.pollingStation FROM PollingStationPartyVotes p WHERE p.election.id = :electionId ORDER BY p.pollingStation")
    List<String> findDistinctPollingStationsByElectionId(@Param("electionId") String electionId);
}
