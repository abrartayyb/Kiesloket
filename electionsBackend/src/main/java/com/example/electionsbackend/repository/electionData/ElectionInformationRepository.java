package com.example.electionsbackend.repository.electionData;

import com.example.electionsbackend.model.electionModels.ElectionInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionInformationRepository extends JpaRepository<Long, ElectionInformation> {
}
