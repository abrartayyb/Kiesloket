package nl.hva.ict.sm3.backend.service;

import nl.hva.ict.sm3.backend.model.Municipality;
import nl.hva.ict.sm3.backend.repository.MunicipalityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipalityService {
private final MunicipalityRepository municipalityRepository;

public MunicipalityService(MunicipalityRepository municipalityRepository) {
    this.municipalityRepository = municipalityRepository;


}
public List<Municipality> getMunicipality() {
 return municipalityRepository.findAll();
}
}
