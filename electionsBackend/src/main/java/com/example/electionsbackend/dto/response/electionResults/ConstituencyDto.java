package com.example.electionsbackend.dto.response.electionResults;

public class ConstituencyDto {
    private Long constituencyId;
    private String constituencyName;
    private Long totalConstituencyVotes;

    public long getConstituencyId() {
        return constituencyId;
    }

    public String getConstituencyName() {
        return constituencyName;
    }

    public void setConstituencyId(long constituencyId) {
        this.constituencyId = constituencyId;
    }

    public void setConstituencyName(String constituencyName) {
        this.constituencyName = constituencyName;
    }

    public void setConstituencyId(Long constituencyId) {
        this.constituencyId = constituencyId;
    }

    public void setTotalConstituencyVotes(Long totalConstituencyVotes) {
        this.totalConstituencyVotes = totalConstituencyVotes;
    }

    public Long getTotalConstituencyVotes() {
        return totalConstituencyVotes;
    }
}
