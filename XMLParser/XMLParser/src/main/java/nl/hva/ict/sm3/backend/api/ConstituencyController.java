package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.Dto.record.ConstituencyRecord;
import nl.hva.ict.sm3.backend.Dto.record.HomePartyRecord;
import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.service.ConstituencyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/constituencies")
public class ConstituencyController {

    private final ConstituencyService constituencyService;

    public ConstituencyController(ConstituencyService constituencyService) {
        this.constituencyService = constituencyService;
    }

    @GetMapping
    public ResponseEntity<List<ConstituencyVotes>> getAll() {
        try {
            return ResponseEntity.ok(constituencyService.getAllConstituencies()); // returns 200 + body.
        } catch (Exception e) {
            return ResponseEntity.notFound().build(); //fallback to 404 on error.
        }


    }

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
            // return the list back as json
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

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


            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

    }
    @GetMapping("/{electionId}/{contestName}/home")
    public ResponseEntity<List<HomePartyRecord>> getByTopParties(
            @PathVariable String electionId,
            @PathVariable  String contestName ) {
        try{
            // call the service to fetch the top 3 paties for the given election and contest.
            List<HomePartyRecord> result = constituencyService.getTopParties(electionId, contestName);
            return ResponseEntity.ok(result);

        } catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }


}
