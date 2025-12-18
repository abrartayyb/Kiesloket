package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.PollingStationCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PollingStationCandidateRepository extends JpaRepository<PollingStationCandidateVotes, Long> {
    List<PollingStationCandidateVotes> findByElectionId(String electionId);

}
