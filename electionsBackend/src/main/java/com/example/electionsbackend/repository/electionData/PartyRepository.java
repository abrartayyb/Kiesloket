package com.example.electionsbackend.repository.electionData;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.electionsbackend.model.electionModels.Party;

@Repository
public interface PartyRepository extends JpaRepository<Party, Long> {
    Optional<Party> findByAffiliationId(long affiliationId);
}
