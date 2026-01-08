package com.example.electionsbackend.repository.electionData;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.MunicipalityCandidateVotes;

@Repository
public interface MunicipalityCandidateRepository extends JpaRepository<MunicipalityCandidateVotes, Long> {
    List<MunicipalityCandidateVotes> findByElectionId(String electionId);
    List<MunicipalityCandidateVotes> findByElectionIdAndMunicipalityId(String electionId, Long municipalityId);
}
