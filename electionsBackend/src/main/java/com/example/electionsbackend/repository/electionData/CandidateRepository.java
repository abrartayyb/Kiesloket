package com.example.electionsbackend.repository.electionData;


import com.example.electionsbackend.model.electionModels.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, String> {
    String getFirstName(String electionId, String candidateId);
    String getLastName(String electionId, String candidateId);
    String getParty(String electionId, String candidateId);
}
