package com.example.electionsbackend.repository.electionData;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.electionsbackend.model.electionModels.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
    Optional<Result> findByElection_IdAndCandidateId(String electionId, String candidateId);
}
