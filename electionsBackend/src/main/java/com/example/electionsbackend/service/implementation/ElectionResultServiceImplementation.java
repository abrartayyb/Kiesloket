package com.example.electionsbackend.service.implementation;

import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.model.electionModels.*;
import com.example.electionsbackend.repository.electionData.ConstituencyRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityRepository;
import com.example.electionsbackend.repository.electionData.NationalVotesRepository;
import com.example.electionsbackend.repository.electionData.PollingStationRepository;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElectionResultServiceImplementation implements ElectionResultServiceInterface {
    private final MunicipalityRepository municipalityRepository;
    private final NationalVotesRepository nationalVotesRepository;
    private final PollingStationRepository pollingStationRepository;
    private final ConstituencyRepository constituencyRepository;

    public ElectionResultServiceImplementation(MunicipalityRepository municipalityRepository,
                                               NationalVotesRepository nationalVotesRepository, PollingStationRepository pollingStationRepository,
                                               ConstituencyRepository constituencyRepository) {
        this.constituencyRepository = constituencyRepository;
        this.municipalityRepository = municipalityRepository;
        this.nationalVotesRepository = nationalVotesRepository;
        this.pollingStationRepository = pollingStationRepository;
    }

    private List<PartyResultDto> totalNationalPartyVotes(String electionId) {
        final List<NationalVotes> results = nationalVotesRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    // If votes come from rejected or uncounted category set the reason (contents) to the partyName value and leave partyId empty
                    if (partyResult.getAffiliationId() == null || partyResult.getAffiliationId().getName() == null) {
                        dto.setPartyId(0L);
                        dto.setPartyName(partyResult.getRejectedReason() != null ? partyResult.getRejectedReason() : partyResult.getUncountedReason());
                    } else {
                        dto.setPartyId(partyResult.getId());
                        dto.setPartyName(partyResult.getAffiliationId().getName());
                    }
                    dto.setTotalPartyVotes(partyResult.getTotalVotes());
                    return dto;
                }).toList();
    }

    private List<PartyResultDto> totalConstituencyPartyVotes(String electionId) {
        final List<ConstituencyVotes> results = constituencyRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    dto.setPartyId(partyResult.getId());
                    dto.setPartyName(partyResult.getParty().getName());
                    dto.setTotalPartyVotes(partyResult.getVotes());
                    return dto;
                }).toList();
    }

    private List<PartyResultDto> totalMunicipalityPartyVotes(String electionId) {
        final List<MunicipalityPartyVotes> results = municipalityRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    dto.setPartyId(partyResult.getId());
                    dto.setPartyName(partyResult.getParty().getName());
                    dto.setTotalPartyVotes(partyResult.getVotes());
                    return dto;
                }).toList();
    }

    private List<PartyResultDto> totalPollingStationPartyVotes(String electionId) {
        final List<PollingStationPartyVotes> results = pollingStationRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    dto.setPartyId(partyResult.getId());
                    dto.setPartyName(partyResult.getParty().getName());
                    dto.setTotalPartyVotes(partyResult.getVotes());
                    return dto;
                }).toList();
    }

    @Override
    public PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId, DataLevel dataLevel) {
        List<PartyResultDto> resultList = getPartyResultDtos(electionId, dataLevel);

        return new PagingResult<>(
                resultList,
                1,
                resultList.size(),
                resultList.size(),
                0,
                resultList.isEmpty());
    }

    private List<PartyResultDto> getPartyResultDtos(String electionId, DataLevel dataLevel) {
        if (dataLevel == DataLevel.national) {
            return totalNationalPartyVotes(electionId);
        } else if (dataLevel == DataLevel.constituency) {
            return totalConstituencyPartyVotes(electionId);
        } else if (dataLevel == DataLevel.municipality) {
            return totalMunicipalityPartyVotes(electionId);
        } else if (dataLevel == DataLevel.pollingStation) {
            return totalPollingStationPartyVotes(electionId);
        }
        return List.of();
    }
}
