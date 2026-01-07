package com.example.electionsbackend.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.AvailableElectionDto;
import com.example.electionsbackend.dto.response.electionResults.CandidateResultsDto;
import com.example.electionsbackend.dto.response.electionResults.LocationDto;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.model.electionModels.Constituency;
import com.example.electionsbackend.model.electionModels.ElectionInformation;
import com.example.electionsbackend.model.electionModels.Municipality;
import com.example.electionsbackend.repository.electionData.ConstituencyRepository;
import com.example.electionsbackend.repository.electionData.ElectionInformationRepository;
import com.example.electionsbackend.repository.electionData.MunicipalityRepository;
import com.example.electionsbackend.repository.electionData.PollingStationPartyRepository;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;
import com.example.electionsbackend.util.PaginationUtils;

@RequestMapping("/api")
@RestController
public class ElectionResultController {
    private final ElectionResultServiceInterface electionResultServiceInterface;
    private final ElectionInformationRepository electionInformationRepository;
    private final ConstituencyRepository constituencyRepository;
    private final MunicipalityRepository municipalityRepository;
    private final PollingStationPartyRepository pollingStationPartyRepository;

    public ElectionResultController(ElectionResultServiceInterface electionResultServiceInterface,
                                   ElectionInformationRepository electionInformationRepository,
                                   ConstituencyRepository constituencyRepository,
                                   MunicipalityRepository municipalityRepository,
                                   PollingStationPartyRepository pollingStationPartyRepository) {
        this.electionResultServiceInterface = electionResultServiceInterface;
        this.electionInformationRepository = electionInformationRepository;
        this.constituencyRepository = constituencyRepository;
        this.municipalityRepository = municipalityRepository;
        this.pollingStationPartyRepository = pollingStationPartyRepository;
    }

    /**
     * Get list of available elections
     * @return list of available elections with id, name and date
     */
    @GetMapping("/availableElections")
    public ResponseEntity<?> getAvailableElections() {
        try {
            List<ElectionInformation> electionInfos = electionInformationRepository.findAll();
            
            List<AvailableElectionDto> availableElections = electionInfos.stream()
                    .map(info -> new AvailableElectionDto(
                            info.getElection().getId(),
                            info.getElectionName(),
                            info.getElectionDate()
                    ))
                    .distinct()
                    .sorted((a, b) -> b.getElectionDate().compareTo(a.getElectionDate())) // Most recent first
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(availableElections);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching available elections: " + e.getMessage());
        }
    }

    /**
     * Get list of constituencies for a specific election
     * @param electionId The election ID
     * @return list of constituencies with name and id
     */
    @GetMapping("/constituencies")
    public ResponseEntity<?> getConstituencies(@RequestParam String electionId) {
        try {
            List<Constituency> constituencies = constituencyRepository.findByElection_IdOrderByNameAsc(electionId);
            
            List<LocationDto> locationDtos = constituencies.stream()
                    .map(c -> new LocationDto(c.getName(), c.getId()))
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(locationDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching constituencies: " + e.getMessage());
        }
    }

    /**
     * Get list of municipalities for a specific election
     * @param electionId The election ID
     * @return list of municipalities with name and id
     */
    @GetMapping("/municipalities")
    public ResponseEntity<?> getMunicipalities(@RequestParam String electionId) {
        try {
            List<Municipality> municipalities = municipalityRepository.findByElection_IdOrderByNameAsc(electionId);
            
            List<LocationDto> locationDtos = municipalities.stream()
                    .map(m -> new LocationDto(m.getName(), m.getId()))
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(locationDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching municipalities: " + e.getMessage());
        }
    }

    /**
     * Get list of polling stations for a specific election
     * @param electionId The election ID
     * @return list of polling station names
     */
    @GetMapping("/pollingStations")
    public ResponseEntity<?> getPollingStations(@RequestParam String electionId) {
        try {
            List<String> pollingStations = pollingStationPartyRepository.findDistinctPollingStationsByElectionId(electionId);
            
            List<LocationDto> locationDtos = pollingStations.stream()
                    .map(LocationDto::new)
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(locationDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching polling stations: " + e.getMessage());
        }
    }

    /**
     * Get the party results depending on data level and returns a list containing partyResultDtos
     * Applying pagination here
     * <p>
     * If the data level is not specified, return the data on national level by default
     * <p>
     *
     * @param electionId
     * @param dataLevel
     * @return party results on a national level using pagination
     */
    @GetMapping("/partyResults")
    public ResponseEntity<?> getPartyResults(@RequestParam String electionId,
                                             @RequestParam DataLevel dataLevel,
                                             @RequestParam(required = false) String location,
                                             @RequestParam(required = false) Integer page,
                                             @RequestParam(required = false) Integer size,
                                             @RequestParam(required = false) String sortField,
                                             @RequestParam(required = false) Sort.Direction direction) {
        try {
            final PaginationRequest paginationRequest = new PaginationRequest();
            final Pageable pageable = PaginationUtils.getPageable(paginationRequest);
            // Set and validate page number
            int pageNum = (page != null && page >= 0) ? page : 0;
            paginationRequest.setPage(pageNum);

            // Set and validate page size
            int pageSize = (size != null && size > 0) ? size : 10;
            paginationRequest.setSize(pageSize);

            // Figure out what the sort field should be

            // Set and validate sort direction
            Sort.Direction sortDir = (direction != null) ? direction : Sort.Direction.DESC;
            paginationRequest.setDirection(sortDir);

            final PagingResult<PartyResultDto> partyResults = electionResultServiceInterface.returnTotalPartyVotes(electionId, dataLevel, location);

            if (partyResults == null) {
                return ResponseEntity.status(HttpStatusCode.valueOf(404)).body("No data could be found.");
            }

            return ResponseEntity.ok(partyResults);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching results: " + e.getMessage());
        }
    }

    /**
     * Get the candidate results depending on data level and returns a list containing candidateResultDtos
     * Applying pagination here
     * <p>
     * If the data level is not specified, return the data on national level by default
     * <p>
     *
     * @param electionId
     * @param dataLevel
     * @return candidate results on a national level using pagination
     */
    @GetMapping("/candidateResults")
    public ResponseEntity<?> getCandidateResults(@RequestParam String electionId,
                                                 @RequestParam DataLevel dataLevel,
                                                 @RequestParam(required = false) String location,
                                                 @RequestParam(required = false) Integer page,
                                                 @RequestParam(required = false) Integer size,
                                                 @RequestParam(required = false) String sortField,
                                                 @RequestParam(required = false) Sort.Direction direction) {
        try {
            final PaginationRequest paginationRequest = new PaginationRequest();
            final Pageable pageable = PaginationUtils.getPageable(paginationRequest);
            // Set and validate page number
            int pageNum = (page != null && page >= 0) ? page : 0;
            paginationRequest.setPage(pageNum);

            // Set and validate page size
            int pageSize = (size != null && size > 0) ? size : 10;
            paginationRequest.setSize(pageSize);

            // Figure out what the sort field should be

            // Set and validate sort direction
            Sort.Direction sortDir = (direction != null) ? direction : Sort.Direction.DESC;
            paginationRequest.setDirection(sortDir);

            final PagingResult<CandidateResultsDto> candidateResults = electionResultServiceInterface.returnCandidateVotes(electionId, dataLevel, location);

            if (candidateResults == null) {
                return ResponseEntity.status(HttpStatusCode.valueOf(404)).body("No data could be found.");
            }

            return ResponseEntity.ok(candidateResults);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(500))
                    .body("Error fetching results: " + e.getMessage());
        }
    }
}
