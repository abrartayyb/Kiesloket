package com.example.electionsbackend.model.electionModels;

public class Candidate {
    private String firstName;
    private String lastName;
    private String initials;
    private String namePrefix;
    private String gender;
    private String locality;
    private String party;
    private int candidateIdentifierId;

    public Candidate(String firstName, String lastName, String initials, String namePrefix,
                     String gender, String locality, String party) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.initials = initials;
        this.namePrefix = namePrefix;
        this.gender = gender;
        this.locality = locality;
        this.party = party;
    }

    public Candidate() {
    }

    // Getters en setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getInitials() {
        return initials;
    }

    public void setInitials(String initials) {
        this.initials = initials;
    }

    public String getNamePrefix() {
        return namePrefix;
    }

    public void setNamePrefix(String namePrefix) {
        this.namePrefix = namePrefix;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public int getCandidateIdentifierId() {
        return candidateIdentifierId;
    }

    public void setCandidateIdentifierId(int candidateIdentifierId) {
        this.candidateIdentifierId = candidateIdentifierId;
    }
}
