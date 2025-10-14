package com.example.electionsbackend.controller;

import com.example.electionsbackend.model.Party;
import com.example.electionsbackend.service.serviceInterface.IPartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/partijen")
public class PartyPageController {

    @Autowired
    private IPartyService partyService;

    // GET all parties
    @GetMapping
    public List<Party> getAllParties() {
        return partyService.getLatestParties();
    }

    // GET party by ID
    @GetMapping("/{id}")
    public Party getPartyById(@PathVariable int id) {
        return partyService.getPartyById(id);
    }

    // POST new party
    @PostMapping
    public Party createParty(@RequestBody Party party) {
        return partyService.saveParty(party);
    }

    // PUT update party
    @PutMapping("/{id}")
    public Party updateParty(@PathVariable int id, @RequestBody Party party) {
        party.setPartyId(id);  // zet ID van path
        partyService.updateParty(party);
        return party;
    }

    // DELETE party
    @DeleteMapping("/{id}")
    public void deleteParty(@PathVariable int id) {
        partyService.deleteParty(id);
    }
}
