package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.Dto.request.ConstituencyRequestDto;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.service.DutchElectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ConstituencyController {

    private final DutchElectionService dutchElectionService;

    public ConstituencyController(DutchElectionService dutchElectionService) {
        this.dutchElectionService = dutchElectionService;
    }

    @GetMapping("/constituencyResult")
    public ResponseEntity<ConstituencyVotes>  getConstituencyResult(ConstituencyRequestDto dto)
    {ConstituencyVotes constituencyVotes = new ConstituencyVotes();
        constituencyVotes.setVotes(dto.getVotes());
        constituencyVotes.setRegisteredName(dto.getRegisterdName());
        return dutchElectionService.getAllConstituencies().
    }
}
