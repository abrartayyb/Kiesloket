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

    public ElectionController(DutchElectionService electionService) {
        this.electionService = electionService;
    }

    /**
     * Processes the result for a specific election.
     * @param electionId the id of the election, e.g. the value of the Id attribute from the ElectionIdentifier tag.
     * @param folderName the name of the folder that contains the XML result files. If none is provided the value from
     *                   the electionId is used.
     * @return Election if the results have been processed successfully. Please be sure yoy don't output all the data!
     * Just the general data about the election should be sent back to the front-end!<br/>
     * <i>If you want to return something else please feel free to do so!</i>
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

    // test
    @GetMapping("/ping")
    public String ping() {
        System.out.println("PING hit");
        return "pong";
    }
}
