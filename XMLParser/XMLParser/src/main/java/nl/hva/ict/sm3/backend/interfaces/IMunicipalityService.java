package nl.hva.ict.sm3.backend.interfaces;

import nl.hva.ict.sm3.backend.Dto.request.MunicipalityDto;

import java.util.List;

public interface IMunicipalityService {
    List<MunicipalityDto> getMunicipalityBiggestParty();

}
