package com.example.electionsbackend.repository.electionData;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.Constituency;

@Repository
public interface ConstituencyRepository extends JpaRepository<Constituency, Long> {
    Optional<Constituency> findByElectionIdAndName(String electionId, String name);
    List<Constituency> findByElection_IdOrderByNameAsc(String electionId);
}
