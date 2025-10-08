//package com.example.electionsbackend.controller;
//
//import com.example.electionsbackend.model.Party;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/partijen")
//public class PartyPageController {
//
//
//    @GetMapping
//    public List<Party> getParty() {
//        return List.of(
//                new Party(1, "PvdA", "Partij A zet zich in voor economische groei en lagere belastingen.", "Oranje tekst", "Jan Jansen", LocalDate.of(2000, 3, 2), LocalDate.now()),
//                new Party(2, "SP", "Partij B focust op duurzaamheid en sociale gelijkheid.", "Rode tekst", "Maria de Vries", LocalDate.of(1995, 12, 25), LocalDate.now())
//                );
//    }
//}
