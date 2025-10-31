package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.Party;

import java.util.List;

public interface IPartyService {

    public Party saveParty(Party party);

    List<Party> getLatestParties();

    Party getPartyById(int id);

    public void updateParty(Party party);

    public void deleteParty(int id);


}