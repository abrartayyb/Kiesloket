package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.Dto.request.ConstituencyRequestDto;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import nl.hva.ict.sm3.backend.service.DutchElectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/constituencies")
public class ConstituencyController {

    private final ConstituencyService constituencyService;

    public ConstituencyController(ConstituencyService constituencyService) {
        this.constituencyService = constituencyService;
    }

    @GetMapping()
    public ResponseEntity<List<ConstituencyVotes>> getAll() {
        try{
            return ResponseEntity.ok(constituencyService.getAllConstituencies()); // returns 200 + body.
        } catch (Exception e){
            return ResponseEntity.notFound().build(); //fallback to 404 on error.
        }


    }



}
