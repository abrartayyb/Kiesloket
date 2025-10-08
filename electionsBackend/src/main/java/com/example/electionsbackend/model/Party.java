//package com.example.electionsbackend.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "parties")
//public class Party {
//    @Id
//    @GeneratedValue(strategy= GenerationType.AUTO)
//    @Column(name = "idParty", nullable = false, unique = true)
//    private int party;
//
//    @Column(name = "name", nullable = false, unique = true, length = 50)
//    private String name;
//
//    @Column(name = "discription", nullable = false, length = 300)
//    private String discription;
//
//    @Column(name = "logo_url", unique = true)
//    private String logo;
//
//    @Column(name = "party_leader", nullable = false)
//    private String leader;
//
//    @Column(name = "active_since", nullable = false)
//    private LocalDate activeSince;
//
//    @Column(name = "active_until", nullable = false)
//    private LocalDate activeUntil;
//
//
//    public Party(int Party, String name, String discription, String logo, String leader, LocalDate activeSince, LocalDate activeUntil) {
//        this.party = party;
//        this.name = name;
//        this.discription = discription;
//        this.logo = logo;
//        this.leader = leader;
//        this.activeSince = activeSince;
//        this.activeUntil = activeUntil;
//    }
//
//    public Party() {
//    }
//
//
//    public int getParty() {
//        return party;
//    }
//
//    public void setParty(int party) {
//        this.party = party;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getDiscription() {
//        return discription;
//    }
//
//    public void setDiscription(String discription) {
//        this.discription = discription;
//    }
//
//    public String getLogo() {
//        return logo;
//    }
//
//    public void setLogo(String logo) {
//        this.logo = logo;
//    }
//
//    public String getLeader() {
//        return leader;
//    }
//
//    public void setLeader(String leader) {
//        this.leader = leader;
//    }
//
//    public LocalDate getActiveSince() {
//        return activeSince;
//    }
//
//    public void setActiveSince(LocalDate activeSince) {
//        this.activeSince = activeSince;
//    }
//
//    public LocalDate getActiveUntil() {
//        return activeUntil;
//    }
//
//    public void setActiveUntil(LocalDate activeUntil) {
//        this.activeUntil = activeUntil;
//    }
//
//
//}



