package nl.hva.ict.sm3.backend.Dto.request;

public class MunicipalityDto {

    private String code;
    private String name;
    private String biggestParty;
    private long votes;

    public MunicipalityDto(String code, String name, String biggestParty, long votes) {
        this.code = code;
        this.name = name;
        this.biggestParty = biggestParty;
        this.votes = votes;
    }

    // Getters and setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBiggestParty() {
        return biggestParty;
    }

    public void setBiggestParty(String biggestParty) {
        this.biggestParty = biggestParty;
    }

    public long getVotes() {
        return votes;
    }

    public void setVotes(long votes) {
        this.votes = votes;
    }
}
