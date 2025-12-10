package com.example.electionsbackend.controller;

import com.example.electionsbackend.util.PaginationUtils;
import com.example.electionsbackend.service.serviceInterface.ElectionResultServiceInterface;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class ElectionResultController {

    /**
     * Get the party results on a national level and returns a list containing partyResultDtos
     * Applying pagination here
     *
     * @param electionId
     * @return party results on a national level using pagination
     */
    @GetMapping("/partyResults")
    public ResponseEntity<?> getPartyResults(@RequestParam String electionId,
                                             @RequestParam(required = false) Integer page,
                                             @RequestParam(required = false) Integer size,
                                             @RequestParam(required = false) String sortField,
                                             @RequestParam(required = false) Sort.Direction direction) {
        final Pageable pageable = PaginationUtils.getPageable(paginationRequest);
        electionResultServiceInterface.returnTotalPartyVotes(electionId);

    }
}
