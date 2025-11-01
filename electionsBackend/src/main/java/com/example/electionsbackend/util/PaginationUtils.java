package com.example.electionsbackend.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.example.electionsbackend.model.dataModel.PaginationRequest;

public class PaginationUtils {

    // Private constructor to prevent instantiation of utility class
    private PaginationUtils() {
        throw new AssertionError("Utility class - should not be instantiated");
    }

    public static Pageable getPageable(PaginationRequest request) {
        return PageRequest.of(
                request.getPage(),
                request.getSize(),
                Sort.by(request.getDirection(), request.getSortField())
        );
    }
}