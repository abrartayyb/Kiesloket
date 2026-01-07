package nl.hva.ict.sm3.backend.utils.xml.transformers;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.ElectionInformation;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;
import nl.hva.ict.sm3.backend.utils.xml.VotesTransformer;

public class DutchElectionInformationTransformer implements VotesTransformer, TagAndAttributeNames {

    private static final Logger log = LogManager.getLogger(DutchElectionInformationTransformer.class);

    private final Election election;
    private ElectionInformation electionInformation;

    public DutchElectionInformationTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerPartyVotes(boolean aggregated, Map<String, String> electionData) {
        log.debug("registerPartyVotes called on ElectionInformation transformer (aggregated={}) - ignoring.", aggregated);
    }

    @Override
    public void registerCandidateVotes(boolean aggregated, Map<String, String> electionData) {
        log.debug("registerCandidateVotes called on ElectionInformation transformer (aggregated={}) - ignoring.", aggregated);
    }

    @Override
    public void registerMetadata(boolean aggregated, Map<String, String> electionData) {
        if (!aggregated) {
            log.debug("Ignoring non-aggregated metadata for election information.");
            return;
        }
        if (this.electionInformation != null) {
            log.debug("ElectionInformation already created, skipping additional metadata.");
            return;
        }

        log.debug("ElectionInformation from metadata: {}", electionData);

        String electionName = electionData.get(ELECTION_NAME);
        String electionDateStr = electionData.get(ELECTION_DATE);

        if (electionName == null || electionDateStr == null) {
            log.warn("Missing electionName or electionDate. name='{}', date='{}'.", electionName,
                    electionDateStr);
            return;
        }

        LocalDate localDate;
        try {
            localDate = LocalDate.parse(electionDateStr);
        } catch (DateTimeParseException ex) {
            log.warn("Could not parse electionDate '{}' as LocalDate. Skipping creation.",
                    electionDateStr);
            return;
        }

        Date utilDate = java.sql.Date.valueOf(localDate);

        ElectionInformation info = new ElectionInformation();
        info.setElection(election);
        info.setElectionName(electionName);
        info.setElectionDate(utilDate);

        election.addElectionInformation(info);

        this.electionInformation = info;

        log.info("Created ElectionInformation: name='{}', date='{}' for election id='{}'.", electionName, utilDate,
                election.getId());
    }
}