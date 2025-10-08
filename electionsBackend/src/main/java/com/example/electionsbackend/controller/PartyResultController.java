package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.PartyResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *Creates a REST endpoint at /api/result.
 *A GET request returns a JSON list with four PartyResult items (party name and seats).
 *CORS lets http://localhost:5173
 *the frontend call this endpoint.
*/
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/result")
public class PartyResultController {

    @GetMapping
        public List<PartyResult> getResults(){
            return List.of(
                    new PartyResult("PVV", 37),
                    new PartyResult("Groenlinks", 25),
                    new PartyResult("VVD", 24),
                    new PartyResult("Nieuw Sociaal Contract", 20)

            );
        }
    }

