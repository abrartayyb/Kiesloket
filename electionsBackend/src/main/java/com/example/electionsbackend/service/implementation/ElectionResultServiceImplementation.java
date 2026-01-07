package com.example.electionsbackend.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.CandidateResultsDto;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.model.electionModels.ConstituencyVotes;
import com.example.electionsbackend.model.electionModels.Municipality;
import com.example.electionsbackend.model.electionModels.MunicipalityCandidateVotes;
import com.example.electionsbackend.model.electionModels.MunicipalityPartyVotes;
import com.example.electionsbackend.model.electionModels.NationalVotes;
import com.example.electionsbackend.model.electionModels.Party;
import com.example.electionsbackend.model.electionModels.PollingStationCandidateVotes;
import com.example.electionsbackend.model.electionModels.PollingStationPartyVotes;
import com.example.electionsbackend.model.electionModels.Result;
import com.example.electionsbackend.repository.electionData.ConstituencyRepository;
import com.example.electionsbackend.repository.electionData.ConstituencyVotesRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityCandidateRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityPartyRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityRepository;
import com.example.electionsbackend.repository.electionData.NationalVotesRepository;
import com.example.electionsbackend.repository.electionData.PartyRepository;
import com.example.electionsbackend.repository.electionData.PollingStationCandidateRepository;
import com.example.electionsbackend.repository.electionData.PollingStationPartyRepository;
import com.example.electionsbackend.repository.electionData.ResultRepository;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;

@Service
public class ElectionResultServiceImplementation implements ElectionResultServiceInterface {

    private final MunicipalityPartyRepository municipalityPartyRepository;
    private final MunicipalityCandidateRepository municipalityCandidateRepository;
    private final NationalVotesRepository nationalVotesRepository;
    private final PollingStationPartyRepository pollingStationPartyRepository;
    private final PollingStationCandidateRepository pollingStationCandidateRepository;
    private final ConstituencyRepository constituencyRepository;
    private final ConstituencyVotesRepository constituencyVotesRepository;
    private final PartyRepository partyRepository;
    private final ResultRepository resultRepository;
    private final MunicipalityRepository municipalityRepository;

    public ElectionResultServiceImplementation(MunicipalityPartyRepository municipalityPartyRepository,
            NationalVotesRepository nationalVotesRepository,
            PollingStationPartyRepository pollingStationPartyRepository,
            ConstituencyRepository constituencyRepository, ConstituencyVotesRepository constituencyVotesRepository,
            PartyRepository partyRepository,
            PollingStationCandidateRepository pollingStationCandidateRepository,
            MunicipalityCandidateRepository municipalityCandidateRepository, ResultRepository resultRepository,
            MunicipalityRepository municipalityRepository) {
        this.constituencyRepository = constituencyRepository;
        this.constituencyVotesRepository = constituencyVotesRepository;
        this.municipalityPartyRepository = municipalityPartyRepository;
        this.nationalVotesRepository = nationalVotesRepository;
        this.pollingStationPartyRepository = pollingStationPartyRepository;
        this.partyRepository = partyRepository;
        this.pollingStationCandidateRepository = pollingStationCandidateRepository;
        this.municipalityCandidateRepository = municipalityCandidateRepository;
        this.resultRepository = resultRepository;
        this.municipalityRepository = municipalityRepository;
    }

    /**
     * Resolve location name to ID based on data level
     *
     * @param electionId
     * @param dataLevel
     * @param location
     * @return location ID or null if not found or not applicable
     */
    private Long resolveLocationId(String electionId, DataLevel dataLevel, String location) {
        if (location == null || location.isEmpty()) {
            return null;
        }

        return switch (dataLevel) {
            case municipality -> {
                Optional<Municipality> municipality = municipalityRepository.findByElectionIdAndName(electionId, location);
                yield municipality.map(Municipality::getId).orElse(null);
            }
            case constituency, pollingStation -> {
                // Handled separately
                yield null;
            }
            default ->
                null;
        };
    }

    /**
     * Add the amount of votes where the candidates have the same party 
     * Party id and election id to get the name from the party table
     * Includes rejected and uncounted votes with their reasons as party names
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
            rejectedDto.setPartyId(0L);
            rejectedDto.setPartyName(reason);
            rejectedDto.setTotalPartyVotes((int) totalRejected);
            rejectedDto.setRejectedReason(reason);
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
            uncountedDto.setPartyId(0L);
            uncountedDto.setPartyName(reason);
            uncountedDto.setTotalPartyVotes((int) totalUncounted);
            uncountedDto.setUncountedReason(reason);
            partyResults.add(uncountedDto);
        });

        return partyResults;
    }

    private List<PartyResultDto> totalConstituencyPartyVotes(String electionId, String contestName) {
        final List<ConstituencyVotes> results = contestName != null
                ? constituencyVotesRepository.findByElectionIdAndContestName(electionId, contestName)
                : constituencyVotesRepository.findByElectionId(electionId);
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

    private List<PartyResultDto> totalMunicipalityPartyVotes(String electionId, Long locationId) {
        final List<MunicipalityPartyVotes> results = locationId != null
                ? municipalityPartyRepository.findByElectionIdAndMunicipalityId(electionId, locationId)
                : municipalityPartyRepository.findByElectionId(electionId);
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

    private List<PartyResultDto> totalPollingStationPartyVotes(String electionId, String pollingStationName) {
        final List<PollingStationPartyVotes> results = pollingStationName != null
                ? pollingStationPartyRepository.findByElectionIdAndPollingStation(electionId, pollingStationName)
                : pollingStationPartyRepository.findByElectionId(electionId);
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
     * Sort by most total party votes
     *
     * @param electionId
     * @param dataLevel
     * @param locationId
     * @return
     */
    @Override
    public PagingResult<PartyResultDto> returnTotalPartyVotes(String electionId, DataLevel dataLevel, String location) {
        // For constituencies and polling stations, use the name directly instead of resolving to ID
        Long locationId = (dataLevel == DataLevel.constituency || dataLevel == DataLevel.pollingStation) 
                ? null 
                : resolveLocationId(electionId, dataLevel, location);
        String locationName = (dataLevel == DataLevel.constituency || dataLevel == DataLevel.pollingStation) 
                ? location 
                : null;
        
        List<PartyResultDto> resultList = getPartyResultDtos(electionId, dataLevel, locationId, locationName);

        // Compute total votes to derive percentage per party for charting
        long totalVotes = resultList.stream()
                .mapToLong(PartyResultDto::getTotalPartyVotes)
                .sum();

        if (totalVotes > 0) {
            resultList.forEach(dto -> {
                double percentage = (dto.getTotalPartyVotes() * 100.0) / totalVotes;
                dto.setVotePercentage(percentage);
            });
        }

        return new PagingResult<>(
                resultList,
                1,
                resultList.size(),
                resultList.size(),
                0,
                resultList.isEmpty());
    }

    private List<PartyResultDto> getPartyResultDtos(String electionId, DataLevel dataLevel, Long locationId, String locationName) {
        if (null != dataLevel) {
            return switch (dataLevel) {
                case national ->
                    totalNationalPartyVotes(electionId);
                case constituency ->
                    totalConstituencyPartyVotes(electionId, locationName);
                case municipality ->
                    totalMunicipalityPartyVotes(electionId, locationId);
                case pollingStation ->
                    totalPollingStationPartyVotes(electionId, locationName);
                default ->
                    List.of();
            };
        }
        return List.of();
    }

    /**
     * Sort by party
     *
     * @param electionId
     * @param dataLevel
     * @param locationId
     * @return
     */
    @Override
    public PagingResult<CandidateResultsDto> returnCandidateVotes(String electionId, DataLevel dataLevel, String location) {
        // For polling stations, use the name directly instead of resolving to ID
        Long locationId = (dataLevel == DataLevel.pollingStation) ? null : resolveLocationId(electionId, dataLevel, location);
        String pollingStationName = (dataLevel == DataLevel.pollingStation) ? location : null;
        
        List<CandidateResultsDto> resultList = getCandidateResultDtos(electionId, dataLevel, locationId, pollingStationName);

        // Compute total candidate votes to derive percentage per candidate for charting
        long totalCandidateVotes = resultList.stream()
                .mapToLong(dto -> dto.getCandidateVotes() != null ? dto.getCandidateVotes() : 0L)
                .sum();

        if (totalCandidateVotes > 0) {
            resultList.forEach(dto -> {
                long votes = dto.getCandidateVotes() != null ? dto.getCandidateVotes() : 0L;
                double percentage = (votes * 100.0) / totalCandidateVotes;
                dto.setVotePercentage(percentage);
            });
        }

        return new PagingResult<>(
                resultList,
                1,
                resultList.size(),
                resultList.size(),
                0,
                resultList.isEmpty());
    }

    /**
     * Candidate votes are NOT available for constituency as per current data
     * parsing
     *
     * @param electionId
     * @param dataLevel
     * @param locationId
     */
    private List<CandidateResultsDto> getCandidateResultDtos(String electionId, DataLevel dataLevel, Long locationId, String pollingStationName) {
        if (null != dataLevel) {
            return switch (dataLevel) {
                case national ->
                    nationalCandidateVotes(electionId);
                case municipality ->
                    municipalityCandidateVotes(electionId, locationId);
                case pollingStation ->
                    pollingStationCandidateVotes(electionId, pollingStationName);
                default ->
                    List.of();
            };
        }
        return List.of();
    }

    private List<CandidateResultsDto> nationalCandidateVotes(String electionId) {
        final List<NationalVotes> results = nationalVotesRepository.findByElectionId(electionId);
        return results.stream()
                .filter(candidateResult -> candidateResult.getCandidateId() != null
                && !"null".equalsIgnoreCase(candidateResult.getCandidateId()))
                .map(candidateResult -> {
                    Result result = resultRepository
                            .findByElection_IdAndCandidateId(electionId, candidateResult.getCandidateId())
                            .orElse(null);

                    String fullName;
                    String partyName;
                    if (result != null) {
                        String firstName = result.getFirstName();
                        String lastName = result.getLastName();
                        fullName = firstName + " " + lastName;
                        partyName = result.getPartyName();
                    } else {
                        fullName = "Unknown candidate " + candidateResult.getCandidateId();
                        partyName = "Unknown party";
                    }

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getTotalVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(partyName);
                    return dto;
                }).toList();
    }

    private List<CandidateResultsDto> municipalityCandidateVotes(String electionId, Long locationId) {
        final List<MunicipalityCandidateVotes> results = locationId != null
                ? municipalityCandidateRepository.findByElectionIdAndMunicipalityId(electionId, locationId)
                : municipalityCandidateRepository.findByElectionId(electionId);
        return results.stream()
                .filter(candidateResult -> candidateResult.getCandidateId() != null
                && !"null".equalsIgnoreCase(candidateResult.getCandidateId()))
                .map(candidateResult -> {
                    Result result = resultRepository
                            .findByElection_IdAndCandidateId(electionId, candidateResult.getCandidateId())
                            .orElse(null);

                    String fullName;
                    String partyName;
                    if (result != null) {
                        String firstName = result.getFirstName();
                        String lastName = result.getLastName();
                        fullName = firstName + " " + lastName;
                        partyName = result.getPartyName();
                    } else {
                        fullName = "Unknown candidate " + candidateResult.getCandidateId();
                        partyName = "Unknown party";
                    }

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(partyName);
                    return dto;
                }).toList();
    }

    private List<CandidateResultsDto> pollingStationCandidateVotes(String electionId, String pollingStationName) {
        final List<PollingStationCandidateVotes> results = pollingStationName != null
                ? pollingStationCandidateRepository.findByElectionIdAndPollingStation(electionId, pollingStationName)
                : pollingStationCandidateRepository.findByElectionId(electionId);
        return results.stream()
                .filter(candidateResult -> candidateResult.getCandidateId() != null
                && !"null".equalsIgnoreCase(candidateResult.getCandidateId()))
                .map(candidateResult -> {
                    Result result = resultRepository
                            .findByElection_IdAndCandidateId(electionId, candidateResult.getCandidateId())
                            .orElse(null);

                    String fullName;
                    String partyName;
                    if (result != null) {
                        String firstName = result.getFirstName();
                        String lastName = result.getLastName();
                        fullName = firstName + " " + lastName;
                        partyName = result.getPartyName();
                    } else {
                        fullName = "Unknown candidate " + candidateResult.getCandidateId();
                        partyName = "Unknown party";
                    }

                    CandidateResultsDto dto = new CandidateResultsDto();
                    dto.setCandidateId(candidateResult.getCandidateId());
                    dto.setCandidateVotes(candidateResult.getVotes());
                    dto.setCandidateName(fullName);
                    dto.setParty(partyName);
                    return dto;
                }).toList();
    }
}
