package com.example.electionsbackend.service.serviceInterface;

import com.example.electionsbackend.model.PartyInformation;

import java.util.List;

public interface IPartyService {

    public PartyInformation saveParty(PartyInformation partyInformation);

    List<PartyInformation> getLatestParties();

    PartyInformation getPartyById(int id);

    public void updateParty(PartyInformation partyInformation);

    public void deleteParty(int id);


}