package com.example.electionsbackend.controller;

import com.example.electionsbackend.dto.PartyResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PartyResultController {

    @GetMapping("/result")
        List<PartyResult> getResults(){
            return List.of(
                    new PartyResult("PVV", 37),
                    new PartyResult("Groenlinks", 25),
                    new PartyResult("VVD", 24),
                    new PartyResult("Nieuw Sociaal Contract", 20)

            );
        }
    }

