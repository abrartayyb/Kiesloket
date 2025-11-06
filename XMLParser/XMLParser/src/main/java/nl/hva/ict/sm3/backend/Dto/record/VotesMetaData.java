package nl.hva.ict.sm3.backend.Dto.record;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public record VotesMetaData(
        String electionId,
        String electionName,
        String electionCategory,
        String electionSubcategory,
        LocalDate electionDate,
        String authorityId,
        String authorityName,
        LocalDateTime creationDateTime,
        String unitId,
        String unitName
) {
    public VotesMetaData {
        Objects.requireNonNull(electionId, "electionId is null");
        Objects.requireNonNull(electionName, "electionName is null");
        Objects.requireNonNull(electionCategory, "electionCategory is null");
        Objects.requireNonNull(electionSubcategory, "electionSubcategory is null");
        Objects.requireNonNull(electionDate, "electionDate is null");
    }
}