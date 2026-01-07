package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.model.PartyInformation;
import com.example.electionsbackend.repository.PartyInformationalRepository;
import com.example.electionsbackend.service.serviceInterface.IPartyService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 * ref:https://javatechonline.com/spring-boot-mvc-crud-example/
 */

@Service
public class PartyServiceImpl implements IPartyService {

    @Autowired
    private PartyInformationalRepository partyInformationalRepository;

    @Override
    public PartyInformation saveParty(PartyInformation partyInformation) {
        return partyInformationalRepository.save(partyInformation);
    }

    @Override
    public List<PartyInformation> getLatestParties() {
        return partyInformationalRepository.findAll();
    }

    @Override
    public PartyInformation getPartyById(int id) {
        Optional<PartyInformation> optional = partyInformationalRepository.findByPartyId(id);
        if(optional.isPresent()){
            return optional.get();
        } else {
            throw new EntityNotFoundException("This party :"+id+"not found");
        }
    }

    @Override
    public void updateParty(PartyInformation partyInformation) {
        partyInformationalRepository.save(partyInformation);
    }

    @Override
    public void deleteParty(int id) {
        partyInformationalRepository.delete(getPartyById(id));
    }

}


