package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.NationalVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NationalVotesRepository extends JpaRepository<NationalVotes, String> {
    List<NationalVotes> findByElectionId(String electionId);
}
