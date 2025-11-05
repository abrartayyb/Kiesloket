package com.example.electionsbackend.dto.request;

public class MunicipalityDto {
    private String code;
    private String name;
    private String biggestParty;
    private int votes;

    public MunicipalityDto(String code, String name, String biggestParty, int votes) {
        this.code = code;
        this.name = name;
        this.biggestParty = biggestParty;
        this.votes = votes;
    }

    // Getters & setters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getBiggestParty() { return biggestParty; }
    public int getVotes() { return votes; }
}
