package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.Party;

import java.util.List;
import java.util.Optional;

public interface IPartyServiceInterface {

    List<Party> getLatestParties();
    Optional<Party> getPartyById(String id);
    public void updateParty(Party party);


}
