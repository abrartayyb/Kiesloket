package nl.hva.ict.sm3.backend.Dto.request;

public class ConstituencyRequestDto {
    private String registerdName;
    private long votes;

    public String getRegisterdName() {
        return registerdName;
    }

    public long getVotes() {
        return votes;
    }

    public void setRegisterdName(String registerdName) {
        this.registerdName = registerdName;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }
}
