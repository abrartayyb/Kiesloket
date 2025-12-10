package com.example.electionsbackend.repository.electionData;

import nl.hva.ict.sm3.backend.model.NationalVotes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NationalVotesRepository extends JpaRepository<String, NationalVotes> {
}
