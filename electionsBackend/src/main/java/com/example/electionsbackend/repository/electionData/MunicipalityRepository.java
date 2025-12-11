package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.Municipality;
import nl.hva.ict.sm3.backend.model.MunicipalityCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipalityRepository extends JpaRepository<Long, MunicipalityCandidateVotes> {
    List<Municipality> findByElectionId(String electionId);
}
