package nl.hva.ict.sm3.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import nl.hva.ict.sm3.backend.Dto.record.ConstituencyRecord;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/constituencies")
public class ConstituencyController {

    private static final Logger log =  LoggerFactory.getLogger(ConstituencyController.class);
    private final ConstituencyService constituencyService;

    public ConstituencyController(ConstituencyService constituencyService) {
        this.constituencyService = constituencyService;
    }

    @Operation(summary = "Get all constituencies",
            description = "Returns all constituencies as DTOs")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })

    @GetMapping
    public ResponseEntity<List<ConstituencyRecord>> getAll() {
        try {
            List<ConstituencyVotes> entities = constituencyService.getAllConstituencies();
            List<ConstituencyRecord> dtoList = new ArrayList<>();

            for (ConstituencyVotes entity : entities) {
                dtoList.add(new ConstituencyRecord(
                        entity.getId(),
                        entity.getRegisteredName(),
                        entity.getVotes(),
                        entity.getContestName()
                ));
                // add record to the list

            }
            log.info("getAllConstituencies returns {} entities", dtoList.size());
            return ResponseEntity.ok(dtoList); // returns 200 + body.
        } catch (Exception e) {
            log.error("Constituency Retrieval Failed", e);
            return ResponseEntity.status(500).body(null);
        }


    }


    @Operation(summary = "Get all constituencies by electionId",
            description = "Returns all constituencies as DTOs")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    // api/constituencies either for TK2023 or TK2021
    // @PathVariable reads the year from the URL
    @GetMapping("/{electionId}")
    public ResponseEntity<List<ConstituencyRecord>> getByElectionId(@PathVariable String electionId) {
        try {
            // data from the service
            List<ConstituencyVotes> entities = constituencyService.getByElection(electionId);
            // empty list for the records
            List<ConstituencyRecord> list = new ArrayList<>();
            for (ConstituencyVotes entity : entities) {
                ConstituencyRecord constituencyRecord = new ConstituencyRecord(
                        entity.getId(),
                        entity.getRegisteredName(),
                        entity.getVotes(),
                        entity.getContestName()
                );
                // add record to the list
                list.add(constituencyRecord);

            }

            log.info("getByElectionId returns {} entities", list.size());
            // return the list back as json
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            log.error("Failed to retrieve constituencies for election {}", electionId, e);
            return ResponseEntity.status(500).body(null);
        }
    }


    @Operation(summary = "Get all constituencies by contest name",
            description = "Returns all constituencies as DTOs")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })

    @GetMapping("/{electionId}/contestName")
    public ResponseEntity<List<ConstituencyRecord>> getByContestName(
            @PathVariable String electionId,
            @RequestParam String contestName) {

        try {
            List<ConstituencyVotes> entities = constituencyService.getByContestName(electionId, contestName);

            List<ConstituencyRecord> list = new ArrayList<>();
            for (ConstituencyVotes entity : entities) {
                list.add(new ConstituencyRecord(
                        entity.getId(),
                        entity.getRegisteredName(),
                        entity.getVotes(),
                        entity.getContestName()
                ));

            }
            log.info("getByContestName returns {} entities", list.size());
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            log.error("Contest Retrieval Failed", e);
            return ResponseEntity.status(500).body(null);
        }

    }





}
