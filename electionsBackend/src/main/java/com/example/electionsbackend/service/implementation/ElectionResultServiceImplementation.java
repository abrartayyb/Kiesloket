package com.example.electionsbackend.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.model.electionModels.ConstituencyVotes;
import com.example.electionsbackend.model.electionModels.MunicipalityPartyVotes;
import com.example.electionsbackend.model.electionModels.NationalVotes;
import com.example.electionsbackend.model.electionModels.Party;
import com.example.electionsbackend.model.electionModels.PollingStationPartyVotes;
import com.example.electionsbackend.repository.electionData.ConstituencyRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityRepository;
import com.example.electionsbackend.repository.electionData.NationalVotesRepository;
import com.example.electionsbackend.repository.electionData.PartyRepository;
import com.example.electionsbackend.repository.electionData.PollingStationRepository;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;

@Service
public class ElectionResultServiceImplementation implements ElectionResultServiceInterface {
    private final MunicipalityRepository municipalityRepository;
    private final NationalVotesRepository nationalVotesRepository;
    private final PollingStationRepository pollingStationRepository;
    private final ConstituencyRepository constituencyRepository;
    private final PartyRepository partyRepository;

    public ElectionResultServiceImplementation(MunicipalityRepository municipalityRepository,
            NationalVotesRepository nationalVotesRepository, PollingStationRepository pollingStationRepository,
            ConstituencyRepository constituencyRepository, PartyRepository partyRepository) {
        this.constituencyRepository = constituencyRepository;
        this.municipalityRepository = municipalityRepository;
        this.nationalVotesRepository = nationalVotesRepository;
        this.pollingStationRepository = pollingStationRepository;
        this.partyRepository = partyRepository;
    }

    /**
     * Add the amount of votes where the candidates have the same party
     * Use the party id and election id to get the name from the party table
     * Also includes rejected and uncounted votes with their reasons as party names
     */
    private List<PartyResultDto> totalNationalPartyVotes(String electionId) {
        final List<NationalVotes> results = nationalVotesRepository.findByElectionId(electionId);
        List<PartyResultDto> partyResults = new ArrayList<>();

        // Process party votes (where partyId is not null)
        Map<Long, List<NationalVotes>> votesByParty = results.stream()
                .filter(vote -> vote.getPartyId() != null)
                .collect(Collectors.groupingBy(NationalVotes::getPartyId));

        // For each party, sum votes and create DTO
        votesByParty.entrySet().forEach(entry -> {
            Long partyDatabaseId = entry.getKey();
            PartyResultDto dto = new PartyResultDto();
            dto.setPartyId(partyDatabaseId);

            // Look up party name by database ID
            Party party = partyRepository.findById(partyDatabaseId).orElse(null);
            String partyName = party != null ? party.getName() : "Unknown Party " + partyDatabaseId;
            dto.setPartyName(partyName);

            long totalVotes = entry.getValue().stream()
                    .mapToLong(NationalVotes::getTotalVotes)
                    .sum();
            dto.setTotalPartyVotes((int) totalVotes);

            partyResults.add(dto);
        });

        // Process rejected votes grouped by rejection reason
        Map<String, List<NationalVotes>> rejectedVotesByReason = results.stream()
                .filter(vote -> vote.getRejectedReason() != null && !vote.getRejectedReason().isEmpty())
                .collect(Collectors.groupingBy(NationalVotes::getRejectedReason));

        rejectedVotesByReason.forEach((reason, votes) -> {
            long totalRejected = votes.stream()
                    .mapToLong(NationalVotes::getTotalVotes)
                    .sum();

            PartyResultDto rejectedDto = new PartyResultDto();
            rejectedDto.setPartyId(0L); // Use 0 for rejected votes
            rejectedDto.setPartyName(reason);
            rejectedDto.setTotalPartyVotes((int) totalRejected);
            partyResults.add(rejectedDto);
        });

        // Process uncounted votes grouped by uncounted reason
        Map<String, List<NationalVotes>> uncountedVotesByReason = results.stream()
                .filter(vote -> vote.getUncountedReason() != null && !vote.getUncountedReason().isEmpty())
                .collect(Collectors.groupingBy(NationalVotes::getUncountedReason));

        uncountedVotesByReason.forEach((reason, votes) -> {
            long totalUncounted = votes.stream()
                    .mapToLong(NationalVotes::getTotalVotes)
                    .sum();

            PartyResultDto uncountedDto = new PartyResultDto();
            uncountedDto.setPartyId(0L); // Use 0 for uncounted votes
            uncountedDto.setPartyName(reason);
            uncountedDto.setTotalPartyVotes((int) totalUncounted);
            partyResults.add(uncountedDto);
        });

        return partyResults;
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
        if (null != dataLevel)
            switch (dataLevel) {
                case national:
                    return totalNationalPartyVotes(electionId);
                case constituency:
                    return totalConstituencyPartyVotes(electionId);
                case municipality:
                    return totalMunicipalityPartyVotes(electionId);
                case pollingStation:
                    return totalPollingStationPartyVotes(electionId);
                default:
                    break;
            }
        return List.of();
    }
}
