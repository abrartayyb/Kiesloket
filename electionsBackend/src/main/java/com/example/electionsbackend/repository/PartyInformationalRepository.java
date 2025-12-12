package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.PartyInformation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PartyInformationalRepository extends JpaRepository<PartyInformation, Integer> {
    Optional<PartyInformation> findByPartyId(int partyId);
}
