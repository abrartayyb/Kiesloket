package nl.hva.ict.sm3.backend.service;


import nl.hva.ict.sm3.backend.Dto.request.MunicipalityDto;
import nl.hva.ict.sm3.backend.model.MunicipalityPartyVotes;
import nl.hva.ict.sm3.backend.repository.MunicipalityPartyVotesRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MunicipalityPartyVotesService {

    private final MunicipalityPartyVotesRepository repository;

    public MunicipalityPartyVotesService(MunicipalityPartyVotesRepository repository) {
        this.repository = repository;
    }

    public List<MunicipalityDto> getMunicipalityBiggestParty() {
        List<MunicipalityPartyVotes> allVotes = repository.findAll();

        // Group by municipality and find biggest party
        Map<Long, MunicipalityPartyVotes> biggestByMunicipality = allVotes.stream()
                .collect(Collectors.toMap(
                        v -> v.getMunicipality().getRegionNumber(),
                        v -> v,
                        (v1, v2) -> v1.getVotes() > v2.getVotes() ? v1 : v2
                ));

        // Convert to DTOs
        return biggestByMunicipality.values().stream()
                .map(vote -> {
                    String paddedCode = String.format("%04d", vote.getMunicipality().getRegionNumber());
                    return new MunicipalityDto(
                            paddedCode,
                            vote.getMunicipality().getName(),
                            vote.getParty().getName(),
                            vote.getVotes()
                    );
                })
                .collect(Collectors.toList());
    }
}
