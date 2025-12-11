package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.ConstituencyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConstituencyRepository extends JpaRepository<Long, ConstituencyVotes> {
    List<ConstituencyVotes> findByElectionId(String electionId);
}
