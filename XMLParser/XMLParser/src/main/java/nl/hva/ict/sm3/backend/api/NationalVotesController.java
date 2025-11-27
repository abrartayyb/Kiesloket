package nl.hva.ict.sm3.backend.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.service.DutchElectionService;
import nl.hva.ict.sm3.backend.service.serviceInterface.NationalVotesServiceInterface;

@RequestMapping("/api")
@RestController
public class NationalVotesController {
    private final NationalVotesServiceInterface nationalVotesServiceInterface;
    private final DutchElectionService electionService;

    public NationalVotesController(NationalVotesServiceInterface nationalVotesServiceInterface,
                                   DutchElectionService electionService) {
        this.nationalVotesServiceInterface = nationalVotesServiceInterface;
        this.electionService = electionService;
    }

    @GetMapping("/nationalVotes/{electionId}")
    public ResponseEntity<?> getNationalVotes(@PathVariable String electionId,
                                              @RequestParam(required = false) String folderName) {
        try {
            return ResponseEntity.ok(nationalVotesServiceInterface.getNationalVotes(electionId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving national votes: " + e.getMessage());
        }
    }

    @PostMapping("/addNationalVotes/{electionId}")
    public ResponseEntity<?> addNationalVotes(@PathVariable String electionId, @RequestParam String folderName) {
        try {
            // Parse the election XML files which includes national votes
            Election election = electionService.readResults(electionId, folderName);

            if (election != null) {
                return ResponseEntity.ok("National votes parsed and saved successfully for election: " + electionId);
            } else {
                return ResponseEntity.badRequest().body("Failed to parse election data");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error processing national votes: " + e.getMessage());
        }
    }
}
