package com.example.electionsbackend.repository.electionData;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.Municipality;

@Repository
public interface MunicipalityRepository extends JpaRepository<Municipality, Long> {
    Optional<Municipality> findByElectionIdAndName(String electionId, String name);
    List<Municipality> findByElection_IdOrderByNameAsc(String electionId);
}
