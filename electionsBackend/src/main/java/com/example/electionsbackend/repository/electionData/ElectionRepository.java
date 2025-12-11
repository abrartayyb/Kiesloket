package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.Election;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionRepository extends JpaRepository<String, Election> {
}
