package com.example.electionsbackend.dto.response.electionResults;

public class VotesDto {
    private boolean uncounted;
    private boolean rejected;
    private String reason;
    private Long amountOfCotes;

    public void setAmountOfCotes(Long amountOfCotes) {
        this.amountOfCotes = amountOfCotes;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setRejected(boolean rejected) {
        this.rejected = rejected;
    }

    public void setUncounted(boolean uncounted) {
        this.uncounted = uncounted;
    }

    public Long getAmountOfCotes() {
        return amountOfCotes;
    }

    public String getReason() {
        return reason;
    }
}
