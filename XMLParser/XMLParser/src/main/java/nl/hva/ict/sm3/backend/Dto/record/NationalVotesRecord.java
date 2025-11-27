package nl.hva.ict.sm3.backend.Dto.record;

public record NationalVotesRecord(
        Long id,
        String partyName,
        Long partyId,
        String rejectedReason,
        String uncountedReason,
        String candidateId,
        Long totalVotes,
        String electionId
) {
}