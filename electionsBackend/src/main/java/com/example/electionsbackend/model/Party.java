package com.example.electionsbackend.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "parties")
public class Party {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int partyId;

    private String name;
    private String logo;
    private String factionleader;
    private String factionleaderPicture;

    @Column(length = 1000)
    private String info;

    @ElementCollection
    private List<String> opinion;

    private Integer seats;
    private String website;
    private Integer founded;

    public Party() {
    }

    public Party(String name, String logo, String factionleader, String factionleaderPicture, String info,
                 List<String> opinion, Integer seats, String website, Integer founded) {
        this.name = name;
        this.logo = logo;
        this.factionleader = factionleader;
        this.factionleaderPicture = factionleaderPicture;
        this.info = info;
        this.opinion = opinion;
        this.seats = seats;
        this.website = website;
        this.founded = founded;
    }

    // Getters & setters hieronder


    public int getPartyId() {
        return partyId;
    }

    public void setPartyId(int partyId) {
        partyId = partyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getFactionleader() {
        return factionleader;
    }

    public void setFactionleader(String factionleader) {
        this.factionleader = factionleader;
    }

    public String getFactionleaderPicture() {
        return factionleaderPicture;
    }

    public void setFactionleaderPicture(String factionleaderPicture) {
        this.factionleaderPicture = factionleaderPicture;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public List<String> getOpinion() {
        return opinion;
    }

    public void setOpinion(List<String> opinion) {
        this.opinion = opinion;
    }

    public Integer getSeats() {
        return seats;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Integer getFounded() {
        return founded;
    }

    public void setFounded(Integer founded) {
        this.founded = founded;
    }
}
