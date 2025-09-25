package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.Party;

import java.util.List;
import java.util.Optional;

public interface PartyServiceInterface {

    List<Party> getLatestParties();
    Optional<Party> getPartyById(String id);


}
