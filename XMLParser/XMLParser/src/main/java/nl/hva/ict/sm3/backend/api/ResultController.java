package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.model.Result;
import nl.hva.ict.sm3.backend.service.ResultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/partyResult")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping
    public ResponseEntity<List<Result>> getAllResults() {
        try {
            return ResponseEntity.ok(resultService.getAllResult());
    } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
