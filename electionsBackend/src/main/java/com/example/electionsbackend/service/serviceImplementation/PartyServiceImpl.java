//package com.example.electionsbackend.service.serviceImplementation;
//
//import com.example.electionsbackend.model.Party;
//import com.example.electionsbackend.repository.PartyRepository;
//import com.example.electionsbackend.service.serviceInterface.IPartyService;
//import jakarta.persistence.EntityNotFoundException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
///*
//*
//*
//* ref:https://javatechonline.com/spring-boot-mvc-crud-example/
// */
//
//@Service
//public class PartyServiceImpl implements IPartyService {
//
//    @Autowired
//    private PartyRepository partyRepository;
//
//    @Override
//    public Party saveParty(Party party) {
//        return partyRepository.save(party);
//    }
//
//    @Override
//    public List<Party> getLatestParties() {
//        return partyRepository.findAll();
//    }
//
//    @Override
//    public Party getPartyById(int id) {
//        Optional<Party> optional = partyRepository.findAllById(id);
//        if(optional.isPresent()){
//            return optional.get();
//        } else {
//            throw new EntityNotFoundException("This party :"+id+"not found");
//        }
//    }
//
//    @Override
//    public void updateParty(Party party) {
//        partyRepository.save(party);
//    }
//
//    @Override
//    public void deleteParty(int id) {
//        partyRepository.delete(getPartyById(id));
//    }
//
//}
//
//
