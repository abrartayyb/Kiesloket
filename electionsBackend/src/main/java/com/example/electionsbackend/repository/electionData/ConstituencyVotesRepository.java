package com.example.electionsbackend.repository.electionData;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.ConstituencyVotes;

@Repository
public interface ConstituencyVotesRepository extends JpaRepository<ConstituencyVotes, Long> {
    List<ConstituencyVotes> findByElectionId(String electionId);

    List<ConstituencyVotes> findByElectionIdAndId(String electionId, Long id);
    
    List<ConstituencyVotes> findByElectionIdAndContestName(String electionId, String contestName);
}
