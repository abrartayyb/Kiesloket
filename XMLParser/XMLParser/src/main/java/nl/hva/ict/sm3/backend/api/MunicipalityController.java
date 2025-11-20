package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.model.Municipality;
import nl.hva.ict.sm3.backend.service.MunicipalityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/municipality")
public class MunicipalityController {
    private final MunicipalityService municipalityService;

    public MunicipalityController(MunicipalityService municipalityService) {
        this.municipalityService = municipalityService;
    }
    @GetMapping
    public ResponseEntity<List<Municipality>>getMunicipality() {
        try{
            return ResponseEntity.ok(municipalityService.getMunicipality());
        }
        catch(Exception e) {
            return ResponseEntity.notFound().build();
        }

    }
}
