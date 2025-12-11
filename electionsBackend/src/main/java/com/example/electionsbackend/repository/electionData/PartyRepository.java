package com.example.electionsbackend.repository.electionData;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.electionsbackend.model.electionModels.Party;

@Repository
public interface PartyRepository extends JpaRepository<Long, Party> {
}
