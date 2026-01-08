package com.example.electionsbackend.repository.electionData;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.MunicipalityPartyVotes;

@Repository
public interface MunicipalityPartyRepository extends JpaRepository<MunicipalityPartyVotes, Long> {
    List<MunicipalityPartyVotes> findByElectionId(String electionId);
    List<MunicipalityPartyVotes> findByElectionIdAndMunicipalityId(String electionId, Long municipalityId);
}
