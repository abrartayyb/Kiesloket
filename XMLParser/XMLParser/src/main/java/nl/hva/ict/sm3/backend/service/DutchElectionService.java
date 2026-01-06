package nl.hva.ict.sm3.backend.service;

import java.io.IOException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.stream.XMLStreamException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xml.sax.SAXException;

import nl.hva.ict.sm3.backend.model.ConstituencyVotes;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Result;
import nl.hva.ict.sm3.backend.repository.ConstituencyRepository;
import nl.hva.ict.sm3.backend.repository.ConstituencyVotesRepository;
import nl.hva.ict.sm3.backend.repository.ElectionRepository;
import nl.hva.ict.sm3.backend.repository.MunicipalityCandidateVotesRepository;
import nl.hva.ict.sm3.backend.repository.MunicipalityPartyVotesRepository;
import nl.hva.ict.sm3.backend.repository.MunicipalityRepository;
import nl.hva.ict.sm3.backend.repository.NationalRepository;
import nl.hva.ict.sm3.backend.repository.PartyRepository;
import nl.hva.ict.sm3.backend.repository.PollingStationCandidateVotesRepository;
import nl.hva.ict.sm3.backend.repository.PollingStationPartyVotesRepository;
import nl.hva.ict.sm3.backend.repository.ResultRepository;
import nl.hva.ict.sm3.backend.utils.PathUtils;
import nl.hva.ict.sm3.backend.utils.xml.DutchElectionParser;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchCandidateTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchConstituencyVotesTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchDefinitionTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchElectionInformationTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchMunicipalityVotesTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchNationalVotesTransformer;
import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchResultTransformer;

/**
 * A demo service for demonstrating how an EML-XML parser can be used inside a backend application.<br/>
 * <br/>
 * <i><b>NOTE: </b>There are some TODO's and FIXME's present that need fixing!</i>
 */
@Service
public class DutchElectionService {

    private final ResultRepository resultRepository; // instance
    private final ConstituencyVotesRepository constituencyVotesRepository;
    private final MunicipalityPartyVotesRepository municipalityPartyVotesRepository;
    private final MunicipalityCandidateVotesRepository municipalityCandidateVotesRepository;
    private final NationalRepository nationalRepository;
    private final PartyRepository partyRepository;
    private final PollingStationPartyVotesRepository pollingStationPartyVotesRepository;
    private final PollingStationCandidateVotesRepository pollingStationCandidateVotesRepository;
    private final ElectionRepository electionRepository;
    private final ConstituencyRepository constituencyRepository;
    private final MunicipalityRepository municipalityRepository;

    public DutchElectionService(ResultRepository resultRepository, MunicipalityRepository municipalityRepository, ConstituencyRepository constituencyRepository, ElectionRepository electionRepository, ConstituencyVotesRepository constituencyVotesRepository, MunicipalityPartyVotesRepository municipalityPartyVotesRepository, MunicipalityCandidateVotesRepository municipalityCandidateVotesRepository, NationalRepository nationalRepository, PartyRepository partyRepository, PollingStationPartyVotesRepository pollingStationPartyVotesRepository, PollingStationCandidateVotesRepository pollingStationCandidateVotesRepository) {
        this.resultRepository = resultRepository;
        this.constituencyVotesRepository = constituencyVotesRepository;
        this.municipalityPartyVotesRepository = municipalityPartyVotesRepository;
        this.municipalityCandidateVotesRepository = municipalityCandidateVotesRepository;
        this.nationalRepository = nationalRepository;
        this.partyRepository = partyRepository;
        this.pollingStationCandidateVotesRepository = pollingStationCandidateVotesRepository;
        this.pollingStationPartyVotesRepository = pollingStationPartyVotesRepository;
        this.electionRepository = electionRepository;
        this.constituencyRepository = constituencyRepository;
        this.municipalityRepository = municipalityRepository;
    }

    @Transactional
    public Election readResults(String electionId, String folderName) {
        System.out.println("Processing files...");

        Election election = new Election(electionId);

        DutchDefinitionTransformer definitionTransformer = new DutchDefinitionTransformer(election);
        DutchCandidateTransformer candidateTransformer = new DutchCandidateTransformer(election);
        DutchResultTransformer resultTransformer = new DutchResultTransformer(election);
        DutchNationalVotesTransformer nationalVotesTransformer = new DutchNationalVotesTransformer(election);
        DutchElectionInformationTransformer electionInformationTransformer = new DutchElectionInformationTransformer(election);
        DutchConstituencyVotesTransformer constituencyVotesTransformer = new DutchConstituencyVotesTransformer(election);
        DutchMunicipalityVotesTransformer municipalityVotesTransformer = new DutchMunicipalityVotesTransformer(election);

        // TODO This lengthy construction of the parser should be replaced with a fitting design pattern!
        //  And refactoring the constructor while your at it is also a good idea.
        DutchElectionParser electionParser = new DutchElectionParser(
                definitionTransformer,
                candidateTransformer,
                resultTransformer,
                nationalVotesTransformer,
                constituencyVotesTransformer,
                municipalityVotesTransformer,
                electionInformationTransformer
        );

        try {
            // Assuming the election data is somewhere on the class-path it should be found.
            // Please note that you can also specify an absolute path to the folder!
            electionParser.parseResults(electionId, PathUtils.getResourcePath("/%s".formatted(folderName)));

            // Do what ever you like to do
            System.out.println("Dutch Election results: " + election);
            // Now is also the time to send the election information to a database for example.


            // Then save them all to the database in one go (saveAll)
            //ref: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/Stream.html
            // ref: https://www.baeldung.com/spring-data-save-saveall
            electionRepository.save(election);


            return election;
        } catch (IOException | XMLStreamException | NullPointerException | ParserConfigurationException |
                 SAXException e) {
            // FIXME You should do here some proper error handling! The code below is NOT how you handle errors properly!
            System.err.println("Failed to process the election results!");
            e.printStackTrace();
            return null;
        }

    }

    // get everything from the database.
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    public List<ConstituencyVotes> getAllConstituencies() {
        return constituencyVotesRepository.findAll();
    }


}
