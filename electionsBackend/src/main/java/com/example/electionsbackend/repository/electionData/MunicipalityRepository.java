package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.MunicipalityCandidateVotes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MunicipalityRepository extends JpaRepository<Long, MunicipalityCandidateVotes> {
}
