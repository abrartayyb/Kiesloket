package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.model.*;
import nl.hva.ict.sm3.backend.service.DefinitionService;
import nl.hva.ict.sm3.backend.service.DutchElectionService;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Demo controller for showing how you could load the election data in the backend.
 */

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("elections")
public class ElectionController {
    private final DutchElectionService electionService;
//    private final DefinitionService definitionService;

    public ElectionController(DutchElectionService electionService) {
        this.electionService = electionService;
    }
//    public DefinitionController(DefinitionService definitionService) { this.definitionService = definitionService; }

    /**
     * Unified method to load election data
     */
    private Election loadElection(String electionId, String folderName) {
        if (folderName == null) folderName = electionId;
        return electionService.readResults(electionId, folderName);
    }

    @GetMapping("{electionId}/structure")
    public National getNationalStructure(@PathVariable String electionId,
                                         @RequestParam(required = false) String folderName) {
        Election election = loadElection(electionId, folderName);
        if (election == null) {
            throw new IllegalStateException("Election data could not be loaded for electionId: " + electionId);
        }
        return election.getNational();
    }

    @GetMapping("{electionId}/pollingStationPartyResult")
    public List<PollingStationPartyVotes> getPollingStationPartyResults(@PathVariable String electionId,
                                                                    @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getPollingStationPartyVotes();
    }

    @GetMapping("{electionId}/pollingStationCandidateResult")
    public List<PollingStationCandidateVotes> getPollingStationCandidateResults(@PathVariable String electionId,
                                                                            @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getPollingStationCandidateVotes();
    }

    @GetMapping("{electionId}/municipalityPartyResult")
    public List<MunicipalityPartyVotes> getMunicipalityPartyResults(@PathVariable String electionId,
                                                                    @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getMunicipalityPartyVotes();
    }

    @GetMapping("{electionId}/municipalityCandidateResult")
    public List<MunicipalityCandidateVotes> getMunicipalityCandidateResults(@PathVariable String electionId,
                                                                            @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getMunicipalityCandidateVotes();
    }


    @GetMapping("{electionId}/partyResult")
    public List<Result> getPartyVotes(@PathVariable String electionId,
                                      @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getResult();
    }

    @GetMapping("{electionId}/party")
    public List<Party> getParties(@PathVariable String electionId,
                                  @RequestParam(required = false) String folderName) {
        return loadElection(electionId, folderName).getParty();
    }

    @GetMapping("/results")
    public List<Result> getResultsFromDb() {
        return electionService.getAllResults();
    }


    @GetMapping("/ping")
    public String ping() {
        System.out.println("PING hit");
        return "pong";
    }
}
