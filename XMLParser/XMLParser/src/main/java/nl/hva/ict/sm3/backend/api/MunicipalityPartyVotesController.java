package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.Dto.request.MunicipalityDto;
import nl.hva.ict.sm3.backend.service.MunicipalityPartyVotesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/municipalityPartyResult")
public class MunicipalityPartyVotesController {

    private final MunicipalityPartyVotesService municipalityPartyVotesService;

    public MunicipalityPartyVotesController(MunicipalityPartyVotesService municipalityPartyVotesService) {
        this.municipalityPartyVotesService = municipalityPartyVotesService;
    }

    @GetMapping("/biggestParty")
    public List<MunicipalityDto> getMunicipalityBiggestParty() {
        return municipalityPartyVotesService.getMunicipalityBiggestParty();
    }
}
