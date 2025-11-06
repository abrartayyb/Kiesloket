package nl.hva.ict.sm3.backend.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nl.hva.ict.sm3.backend.service.serviceInterface.NationalVotesServiceInterface;

@RequestMapping("/api")
@RestController
public class NationalVotesController {
    private final NationalVotesServiceInterface nationalVotesServiceInterface;

    public NationalVotesController(NationalVotesServiceInterface nationalVotesServiceInterface) {
        this.nationalVotesServiceInterface = nationalVotesServiceInterface;
    }


    @GetMapping("/nationalVotes/{electionId}")
    public ResponseEntity<?> getNationalVotes(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/addNationalVotes/{electionId}")
    public ResponseEntity<?> addNationalVotes(@PathVariable String electionId) {
        return ResponseEntity.notFound().build();
    }
}
