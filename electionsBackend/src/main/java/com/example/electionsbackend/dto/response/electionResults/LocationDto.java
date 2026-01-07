package com.example.electionsbackend.dto.response.electionResults;

public class LocationDto {
    private String name;
    private Long id;

    public LocationDto() {
    }

    public LocationDto(String name, Long id) {
        this.name = name;
        this.id = id;
    }

    public LocationDto(String name) {
        this.name = name;
        this.id = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
