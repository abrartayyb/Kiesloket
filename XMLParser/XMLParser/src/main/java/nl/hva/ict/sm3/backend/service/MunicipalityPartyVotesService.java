//package nl.hva.ict.sm3.backend.service;
//
//import nl.hva.ict.sm3.backend.model.Election;
//import nl.hva.ict.sm3.backend.model.MunicipalityPartyVotes;
//import nl.hva.ict.sm3.backend.repository.MunicipalityPartyVotesRepository;
//import nl.hva.ict.sm3.backend.repository.NationalRepository;
//import nl.hva.ict.sm3.backend.utils.PathUtils;
//import nl.hva.ict.sm3.backend.utils.xml.DefinitionParser;
//import nl.hva.ict.sm3.backend.utils.xml.transformers.DutchDefinitionTransformer;
//import org.springframework.stereotype.Service;
//import org.xml.sax.SAXException;
//
//import javax.xml.parsers.ParserConfigurationException;
//import javax.xml.stream.XMLStreamException;
//import java.io.IOException;
//
//@Service
//public class MunicipalityPartyVotesService {
//
//        private final MunicipalityPartyVotesRepository municipalityPartyVotesRepository;
//
//        public MunicipalityPartyVotesService(  MunicipalityPartyVotesRepository municipalityPartyVotesRepository) {
//            this.municipalityPartyVotesRepository = municipalityPartyVotesRepository;
//        }
//
//        public MunicipalityPartyVotes getMunicipalityPartyVotes(String electionId, String folderName) {
//            System.out.println("Processing files...");
//
//            Election election = new Election(electionId);
//
//
//
//    }
//
//}
//
