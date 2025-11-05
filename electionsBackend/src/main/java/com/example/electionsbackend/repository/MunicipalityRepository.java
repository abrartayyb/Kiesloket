package com.example.electionsbackend.repository;

import com.example.electionsbackend.dto.request.MunicipalityDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipalityRepository extends JpaRepository<MunicipalityEntity, Long> {

    @Query("SELECT new com.example.electionsbackend.dto.request.MunicipalityDto(" +
            "v.municipalityCode, v.municipalityName, v.partyName, v.votes) " +
            "FROM VoteEntity v " +
            "WHERE v.votes = (" +
            "   SELECT MAX(v2.votes) FROM VoteEntity v2 WHERE v2.municipalityCode = v.municipalityCode" +
            ")")
    List<MunicipalityDto> findBiggestPartyPerMunicipality();
}
