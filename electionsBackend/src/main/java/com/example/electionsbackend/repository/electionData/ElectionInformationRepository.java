package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.ElectionInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionInformationRepository extends JpaRepository<Long, ElectionInformation> {
}
