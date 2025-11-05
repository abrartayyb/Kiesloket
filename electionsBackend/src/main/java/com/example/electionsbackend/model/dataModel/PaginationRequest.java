package com.example.electionsbackend.model.dataModel;

import org.springframework.data.domain.Sort;

public class PaginationRequest {
    private Integer page = 0;
    private Integer size = 10;
    private String sortField = "id";
    private Sort.Direction direction = Sort.Direction.DESC;

    // Getters
    public Integer getPage() {
        return page;
    }

    public Integer getSize() {
        return size;
    }

    public String getSortField() {
        return sortField;
    }

    public Sort.Direction getDirection() {
        return direction;
    }

    // Setters
    public void setPage(Integer page) {
        this.page = page;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public void setSortField(String sortField) {
        this.sortField = sortField;
    }

    public void setDirection(Sort.Direction direction) {
        this.direction = direction;
    }

    // Default constructor with default values
    public PaginationRequest() {
    }

    // Constructor with all fields
    public PaginationRequest(Integer page, Integer size, String sortField, Sort.Direction direction) {
        this.page = page != null ? page : 0;
        this.size = size != null ? size : 10;
        this.sortField = sortField != null ? sortField : "id";
        this.direction = direction != null ? direction : Sort.Direction.DESC;
    }
}