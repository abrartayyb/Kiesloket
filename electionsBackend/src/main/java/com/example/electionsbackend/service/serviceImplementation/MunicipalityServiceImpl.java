package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.dto.request.MunicipalityDto;
import com.example.electionsbackend.repository.MunicipalityRepository;
import com.example.electionsbackend.service.serviceInterface.IMunicipalityService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipalityServiceImpl implements IMunicipalityService {

    private final MunicipalityRepository repository;

    public MunicipalityServiceImpl(MunicipalityRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<MunicipalityDto> getMunicipalityBiggestParty() {
        return repository.findBiggestPartyPerMunicipality();
    }
}
