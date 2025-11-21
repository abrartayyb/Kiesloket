package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.dto.request.MunicipalityDto;
import java.util.List;

public interface IMunicipalityService {

    /**
     * Returns a list of municipalities with their biggest party and votes.
     *
     * @return List of MunicipalityDto
     */
    List<MunicipalityDto> getMunicipalityBiggestParty();
}
