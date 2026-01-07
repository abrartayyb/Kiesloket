package com.example.electionsbackend.controller;

import com.example.electionsbackend.model.PartyInformation;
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
    public List<PartyInformation> getAllParties() {
        return partyService.getLatestParties();
    }

    // GET party by ID
    @GetMapping("/{id}")
    public PartyInformation getPartyById(@PathVariable int id) {
        return partyService.getPartyById(id);
    }

    // POST new party
    @PostMapping
    public PartyInformation createParty(@RequestBody PartyInformation partyInformation) {
        return partyService.saveParty(partyInformation);
    }

    // PUT update party
    @PutMapping("/{id}")
    public PartyInformation updateParty(@PathVariable int id, @RequestBody PartyInformation partyInformation) {
        partyInformation.setPartyId(id);  // zet ID van path
        partyService.updateParty(partyInformation);
        return partyInformation;
    }

    // DELETE party
    @DeleteMapping("/{id}")
    public void deleteParty(@PathVariable int id) {
        partyService.deleteParty(id);
    }
}
