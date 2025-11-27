package nl.hva.ict.sm3.backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import nl.hva.ict.sm3.backend.service.DutchElectionService;

/**
 * Defines the order in which database tables should be loaded before the application is ready.
 * This ensures proper referential integrity and prevents foreign key constraint violations.
 * <p>
 * Loading Order:
 * 1. Election (root entity)
 * 2. National (linked to Election)
 * 3. Party (linked to Election, loaded from definition files)
 * 4. Constituency (linked to National and Election)
 * 5. Municipality (linked to Constituency and Election)
 * 6. Result (candidate/party definitions, linked to Election)
 * 7. ConstituencyVotes (linked to Election and Constituency)
 * 8. MunicipalityPartyVotes (linked to Election, Municipality, and Party)
 * 9. MunicipalityCandidateVotes (linked to Election, Municipality)
 * 10. PollingStationPartyVotes (linked to Election, Municipality, and Party)
 * 11. PollingStationCandidateVotes (linked to Election, Municipality)
 * 12. NationalVotes (linked to Election and Party)
 * <p>
 * Note: The actual loading is done by DutchElectionParser which processes XML files
 * in the following order:
 * - Structure/Definition files (creates National, Constituencies, Municipalities, Parties)
 * - Candidate lists (creates Results/Candidates)
 * - Vote files (creates all vote records)
 * <p>
 * This was added as Hibernate kept messing up the Foreign Keys upon my restarting of the server
 */
@Configuration
public class DataLoadingOrder {

    private static final Logger log = LoggerFactory.getLogger(DataLoadingOrder.class);

    /**
     * Optional: Automatically load default election data on startup.
     * Uncomment the @Bean annotation to enable automatic data loading.
     */
    @Order(1)
    public CommandLineRunner loadDefaultElectionData(DutchElectionService electionService) {
        return args -> {
            log.info("=== Database Loading Order ===");
            log.info("1. Election (root entity)");
            log.info("2. National (one-to-one with Election)");
            log.info("3. Party (linked to Election)");
            log.info("4. Constituency (linked to National and Election)");
            log.info("5. Municipality (linked to Constituency and Election)");
            log.info("6. Result/Candidates (linked to Election)");
            log.info("7. ConstituencyVotes (depends on Election, Constituency)");
            log.info("8. MunicipalityPartyVotes (depends on Election, Municipality, Party)");
            log.info("9. MunicipalityCandidateVotes (depends on Election, Municipality)");
            log.info("10. PollingStationPartyVotes (depends on Election, Municipality, Party)");
            log.info("11. PollingStationCandidateVotes (depends on Election, Municipality)");
            log.info("12. NationalVotes (depends on Election, Party)");
            log.info("===============================");
        };
    }
}
