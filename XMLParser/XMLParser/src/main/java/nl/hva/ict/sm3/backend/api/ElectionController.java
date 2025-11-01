package nl.hva.ict.sm3.backend.api;

import nl.hva.ict.sm3.backend.model.*;
import nl.hva.ict.sm3.backend.service.DutchElectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Demo controller for showing how you could load the election data in the backend.
 */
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
    @PostMapping("{electionId}")
    public Election readResults(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        if (folderName == null) {
            return electionService.readResults(electionId, electionId);
        } else {
            return electionService.readResults(electionId, folderName);
        }
    }

    @GetMapping("{electionId}/structure")
    public National readNationalStructure(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        Election election = readResults(electionId, folderName);
        if (election == null) {
            throw new IllegalStateException("Election data could not be loaded for electionId: " + electionId);
        }
        return election.getNational();
    }

    @GetMapping("{electionId}/constituencyResult")
    public List<ConstituencyVotes>  readConstituencyResults(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        Election election = readResults(electionId, folderName);
        return election.getConstituencyVotes();
    }

    @GetMapping("{electionId}/municipalityPartyResult")
    public List<MunicipalityPartyVotes>  readMunicipalityPartyResults(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        Election election = readResults(electionId, folderName);
        return election.getMunicipalityPartyVotes();
    }
    @GetMapping("{electionId}/municipalityCandidateResult")
    public List<MunicipalityCandidateVotes>  readMunicipalityCandidateResults(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        Election election = readResults(electionId, folderName);
        return election.getMunicipalityCandidateVotes();
    }
    @GetMapping("{electionId}/partyResult")
    public List<Result> readPartyVotes(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
        Election election = readResults(electionId, folderName);
        return election.getResult();
    }

//    @GetMapping("{electionId}/municipalty")
//    public List<Municipality> readMunicipalities(@PathVariable String electionId, @RequestParam(required = false) String folderName) {
//        Election election = readResults(electionId, folderName);
//        return election.addMunicipality();
//    }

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
