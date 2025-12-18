package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.MunicipalityCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipalityCandidateRepository extends JpaRepository<MunicipalityCandidateVotes, Long> {
    List<MunicipalityCandidateVotes> findByElectionId(String electionId);

}
