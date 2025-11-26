package nl.hva.ict.sm3.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import nl.hva.ict.sm3.backend.Dto.record.ConstituencyRecord;
import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/constituencies")
public class ConstituencyController {

    private static final Logger log = LoggerFactory.getLogger(ConstituencyController.class);
    private final ConstituencyService constituencyService;

    public ConstituencyController(ConstituencyService constituencyService) {
        this.constituencyService = constituencyService;
    }

    @GetMapping
    public ResponseEntity<List<ConstituencyRecord>> getAll() {
        try {
            List<ConstituencyRecord> dto = constituencyService.getAllConstituencyRecords();
            log.info("getAll returns {} records", dto.size());
            return ResponseEntity.ok(dto);

        } catch (Exception e) {
            log.error("Constituency Retrieval Failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{electionId}")
    public ResponseEntity<List<ConstituencyRecord>> getByElectionId(@PathVariable String electionId) {
        try {
            List<ConstituencyRecord> dto = constituencyService.getConstituencyRecordsByElection(electionId);
            log.info("getByElectionId returns {} records", dto.size());
            return ResponseEntity.ok(dto);

        } catch (Exception e) {
            log.error("Failed to retrieve constituencies for {}", electionId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{electionId}/contestName")
    public ResponseEntity<List<ConstituencyRecord>> getByContestName(
            @PathVariable String electionId,
            @RequestParam String contestName) {

        try {
            List<ConstituencyRecord> dto =
                    constituencyService.getConstituencyRecordsByContest(electionId, contestName);

            log.info("getByContestName returns {} records", dto.size());
            return ResponseEntity.ok(dto);

        } catch (Exception e) {
            log.error("Contest Retrieval Failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{electionId}/home")
    public ResponseEntity<Map<String, List<HomePartyRecord>>> getAllTopThree(
            @PathVariable String electionId) {

        try {
            return ResponseEntity.ok(
                    constituencyService.getAllTopThree(electionId)
            );

        } catch (Exception e) {
            log.error("getAllTopThree failed for {}", electionId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
