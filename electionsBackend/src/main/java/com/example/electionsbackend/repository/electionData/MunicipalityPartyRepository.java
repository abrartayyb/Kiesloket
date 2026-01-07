package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.MunicipalityPartyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipalityPartyRepository extends JpaRepository<MunicipalityPartyVotes, Long> {
    List<MunicipalityPartyVotes> findByElectionId(String electionId);
}
