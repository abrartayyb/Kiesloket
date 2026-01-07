package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.request.DataLevel;
import com.example.electionsbackend.dto.response.electionResults.CandidateResultsDto;
import com.example.electionsbackend.dto.response.electionResults.PartyResultDto;
import com.example.electionsbackend.model.dataModel.PaginationRequest;
import com.example.electionsbackend.model.dataModel.PagingResult;
import com.example.electionsbackend.util.PaginationUtils;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class ElectionResultController {
    private final ElectionResultServiceInterface electionResultServiceInterface;

    public ElectionResultController(ElectionResultServiceInterface electionResultServiceInterface) {
        this.electionResultServiceInterface = electionResultServiceInterface;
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

            final PagingResult<PartyResultDto> partyResults = electionResultServiceInterface.returnTotalPartyVotes(electionId, dataLevel);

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

            final PagingResult<CandidateResultsDto> candidateResults = electionResultServiceInterface.returnCandidateVotes(electionId, dataLevel);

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
