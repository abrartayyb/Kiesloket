package com.example.electionsbackend.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.electionsbackend.dto.response.electionResults.CandidateResultsDto;
import com.example.electionsbackend.model.electionModels.*;
import com.example.electionsbackend.repository.electionData.*;
import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;

import static org.apache.logging.log4j.util.Strings.concat;

@Service
public class ElectionResultServiceImplementation implements ElectionResultServiceInterface {
    private final MunicipalityPartyRepository municipalityPartyRepository;
    private final MunicipalityCandidateRepository municipalityCandidateRepository;
    private final NationalVotesRepository nationalVotesRepository;
    private final PollingStationPartyRepository pollingStationPartyRepository;
    private final PollingStationCandidateRepository pollingStationCandidateRepository;
    private final ConstituencyRepository constituencyRepository;
    private final PartyRepository partyRepository;
    private final CandidateRepository candidateRepository;
    private StringBuilder stringBuilder = new StringBuilder();
    private String firstName;
    private String lastName;

    public ElectionResultServiceImplementation(MunicipalityPartyRepository municipalityPartyRepository,
                                               NationalVotesRepository nationalVotesRepository, PollingStationPartyRepository pollingStationPartyRepository,
                                               ConstituencyRepository constituencyRepository, PartyRepository partyRepository, PollingStationCandidateRepository pollingStationCandidateRepository, MunicipalityCandidateRepository municipalityCandidateRepository, CandidateRepository candidateRepository) {
        this.constituencyRepository = constituencyRepository;
        this.municipalityPartyRepository = municipalityPartyRepository;
        this.nationalVotesRepository = nationalVotesRepository;
        this.pollingStationPartyRepository = pollingStationPartyRepository;
        this.partyRepository = partyRepository;
        this.pollingStationCandidateRepository = pollingStationCandidateRepository;
        this.municipalityCandidateRepository = municipalityCandidateRepository;
        this.candidateRepository = candidateRepository;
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
                    dto.setLocation(partyResult.getContestName());
                    return dto;
                }).toList();
    }

    private List<PartyResultDto> totalMunicipalityPartyVotes(String electionId) {
        final List<MunicipalityPartyVotes> results = municipalityPartyRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    dto.setPartyId(partyResult.getId());
                    dto.setPartyName(partyResult.getParty().getName());
                    dto.setTotalPartyVotes(partyResult.getVotes());
                    dto.setLocation(partyResult.getMunicipality().getName());
                    return dto;
                }).toList();
    }

    private List<PartyResultDto> totalPollingStationPartyVotes(String electionId) {
        final List<PollingStationPartyVotes> results = pollingStationPartyRepository.findByElectionId(electionId);
        return results.stream()
                .map(partyResult -> {
                    PartyResultDto dto = new PartyResultDto();
                    dto.setPartyId(partyResult.getId());
                    dto.setPartyName(partyResult.getParty().getName());
                    dto.setTotalPartyVotes(partyResult.getVotes());
                    dto.setLocation(partyResult.getPollingStation());
                    return dto;
                }).toList();
    }

    /**
     * TODO Sort by most total party votes
     *
     * @param electionId
     * @param dataLevel
     * @return
     */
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

    /**
     * TODO sort by party
     *
     * @param electionId
     * @param dataLevel
     * @return
     */
    @Override
    public PagingResult<CandidateResultsDto> returnCandidateVotes(String electionId, DataLevel dataLevel) {
        List<CandidateResultsDto> resultList = getCandidateResultDtos(electionId, dataLevel);

        return new PagingResult<>(
                resultList,
                1,
                resultList.size(),
                resultList.size(),
                0,
                resultList.isEmpty());
    }

    /**
     * Candidate votes are NOT available for constituency as oer current data parsing
     *
     * @param electionId
     * @param dataLevel
     */
    private List<CandidateResultsDto> getCandidateResultDtos(String electionId, DataLevel dataLevel) {
        if (null != dataLevel)
            switch (dataLevel) {
                case national:
                    return nationalCandidateVotes(electionId);
                case municipality:
                    return municipalityCandidateVotes(electionId);
                case pollingStation:
                    return pollingStationCandidateVotes(electionId);
                default:
                    break;
            }
        return List.of();
    }

    private List<CandidateResultsDto> nationalCandidateVotes(String electionId) {
        final List<NationalVotes> results = nationalVotesRepository.findByElectionId(electionId);
        return results.stream()
                .map(candidateResult -> {
                    Candidate candidate = candidateRepository.getCandidateByCandidateId(candidateResult.getCandidateId());
                    String firstName = candidate.getFirstName();
                    String lastName = candidate.getLastName();
                    String fullName = firstName + " " + lastName;

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getTotalVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(candidate.getParty());
                    return dto;
                }).toList();
    }

    private List<CandidateResultsDto> municipalityCandidateVotes(String electionId) {
        final List<MunicipalityCandidateVotes> results = municipalityCandidateRepository.findByElectionId(electionId);
        return results.stream()
                .map(candidateResult -> {
                    Candidate candidate = candidateRepository.getCandidateByCandidateId(candidateResult.getCandidateId());
                    String firstName = candidate.getFirstName();
                    String lastName = candidate.getLastName();
                    String fullName = firstName + " " + lastName;

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(candidate.getParty());
                    return dto;
                }).toList();
    }

    private List<CandidateResultsDto> pollingStationCandidateVotes(String electionId) {
        final List<PollingStationCandidateVotes> results = pollingStationCandidateRepository.findByElectionId(electionId);
        return results.stream()
                .map(candidateResult -> {
                    Candidate candidate = candidateRepository.getCandidateByCandidateId(candidateResult.getCandidateId());
                    String firstName = candidate.getFirstName();
                    String lastName = candidate.getLastName();
                    String fullName = firstName + " " + lastName;

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(candidate.getParty());
                    return dto;
                }).toList();
    }
}
