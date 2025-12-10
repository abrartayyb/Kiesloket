package com.example.electionsbackend.controller;

import com.example.electionsbackend.util.PaginationUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.electionsbackend.service.serviceInterface.ElectionResultComparingServiceInterface;


@RequestMapping("/api/compare")
@RestController
public class ElectionResultComparingController {
    private final ElectionResultComparingServiceInterface electionResultComparingServiceInterface;

    public ElectionResultComparingController(ElectionResultComparingServiceInterface electionResultComparingServiceInterface) {
        this.electionResultComparingServiceInterface = electionResultComparingServiceInterface;
    }

//    /**
//     * Fetch available elections to display to user/show results of
//     * Returns a list of available elections -- election date, name and id
//     * The ID will in turn be used to find the results and compare
//     *
//     * @param firstElectionId -- optional request parameter, used when fetching the available data to compare against
//     * @return a list of available election data (ElectionInformational)
//     */
//    @GetMapping("/available")
//    public ResponseEntity<?> getAvailableElections(@RequestParam String firstElectionId) {
//        return ResponseEntity.notFound().build();
//    }
//
//    /**
//     * Returns the available data levels to compare specific elections on
//     *
//     * @param firstElectionId
//     * @param secondElectionId
//     * @return List of data levels at which both elections can be compared
//     */
//    @GetMapping("/availableLevels/{electionId}")
//    public ResponseEntity<?> getAvailableDatalevels(@RequestParam String firstElectionId, @RequestParam String secondElectionId) {
//        return ResponseEntity.notFound().build();
//    }
//
//    /**
//     * Get the selected election IDs to compare. If only one election has been selected, return only the data for that election.
//     *
//     * @param firstElectionId  -- Election data to compare or to fetch for solo display
//     * @param secondElectionId -- Election to compare or to fetch for solo display
//     * @param dataLevel        -- Datalevel to compare elections at
//     * @return Comparison of the elections. Should contain both election data on the specifically selected level.
//     */
//    @GetMapping("")
//    public ResponseEntity<?> getNationalVotes(@RequestParam String firstElectionId,
//                                              @RequestParam String secondElectionId, @RequestParam DataLevel dataLevel) {
//        return ResponseEntity.notFound().build();
//    }
}