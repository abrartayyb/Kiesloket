package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.Constituency;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConstituencyRepository extends JpaRepository<Long, ConstituencyVotes> {
    List<Constituency> findByElectionId(String electionId);
}
