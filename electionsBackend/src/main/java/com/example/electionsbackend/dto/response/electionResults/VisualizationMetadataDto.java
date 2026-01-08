package com.example.electionsbackend.dto.response.electionResults;

/**
 * DTO for graph visualizations
 */
public class VisualizationMetadataDto {
    private String color;
    private String abbreviation;
    private Integer seats;  // Seat distribution charts
    private String trend;   // "up", "down", "stable" - for comparison charts
    private Double trendPercentage; // Percentage change from previous election

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public Integer getSeats() {
        return seats;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public String getTrend() {
        return trend;
    }

    public void setTrend(String trend) {
        this.trend = trend;
    }

    public Double getTrendPercentage() {
        return trendPercentage;
    }

    public void setTrendPercentage(Double trendPercentage) {
        this.trendPercentage = trendPercentage;
    }
}
