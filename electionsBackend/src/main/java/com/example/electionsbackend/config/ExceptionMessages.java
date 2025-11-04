package com.example.electionsbackend.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ExceptionMessages {
    public static final ResponseEntity<String> POST_DOES_NOT_EXIST = ResponseEntity.status(HttpStatus.NOT_FOUND).body("The post you are looking for does not exist.");
    public static final ResponseEntity<String> FAILURE_TO_FIND = ResponseEntity.status(HttpStatus.NOT_FOUND).body("We couldn't find what you were looking for.");
    public static final ResponseEntity<String> DATABASE_ERROR = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong when performing this action.");
    public static final ResponseEntity<String> NO_ACCESS_RIGHTS = ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not have the right permissions for this action.");
    public static final ResponseEntity<String> INPUT_TOO_BIG = ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Input above character limit.");
    public static final ResponseEntity<String> ACTION_SUCCESSFUL = ResponseEntity.status(HttpStatus.ACCEPTED).body("Action successful.");
}
