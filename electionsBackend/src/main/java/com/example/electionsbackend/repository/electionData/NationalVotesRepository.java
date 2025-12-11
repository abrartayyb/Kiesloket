package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.NationalVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NationalVotesRepository extends JpaRepository<String, NationalVotes> {
    List<NationalVotes> findByElectionId(String electionId);
}
