//package nl.hva.ict.sm3.backend.api;
//
//import nl.hva.ict.sm3.backend.model.*;
//import nl.hva.ict.sm3.backend.service.DefinitionService;
//import nl.hva.ict.sm3.backend.service.MunicipalityPartyVotesService;
//import org.springframework.web.bind.annotation.*;
//
//
//
//@RestController
//@RequestMapping("/api/definition")
//public class MunicipalityPartyVotesController {
//    private final MunicipalityPartyVotesService MunicipalityPartyVotesService;
////    private final DutchElectionService electionService;
//
//    public MunicipalityPartyVotesController(MunicipalityPartyVotesService municipalityPartyVotesService) { this.MunicipalityPartyVotesService = municipalityPartyVotesService; }
//    /**
//     * Unified method to load election data
//     */
//
//
////    @GetMapping("{electionId}/structure")
////    public National getNationalStructure(@PathVariable String electionId,
////                                         @RequestParam(required = false) String folderName) {
////        Election election = loadElection(electionId, folderName);
////        if (election == null) {
////            throw new IllegalStateException("Election data could not be loaded for electionId: " + electionId);
////        }
////        return election.getNational();
////    }
//}
//
