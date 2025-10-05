//package com.example.electionsbackend.controller;
//
//
////import com.example.electionsbackend.model.Party;
////import com.example.electionsbackend.service.serviceInterface.IPartyService;
//import org.hibernate.metamodel.model.domain.AbstractIdentifiableType;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.util.List;
//
//import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
//
//@Controller
//@RequestMapping("/party")
//public class HomePageController {
//
//    @Autowired
////    private IPartyService service;
//
//
//
//    @GetMapping("/")
//    public String showHomePage() {
//        return "homePage";
//    }
//
//    /*
//     *
//     * @ModelAttribute is an annotation that binds a method parameter or method
//     return value to a named model attribute, and then it exposes it to a web view
//     */
//    @PostMapping("/save")
//    public String saveParty(
//            @ModelAttribute Party party,
//            Model model
//    ) {
//        service.saveParty(party);
//        int id = service.saveParty(party).getParty();
//        return "homePage";
//    }
//
//    @GetMapping("/getLatestParties")
//    public String getLatestParties (
//    ) {
//        List<Party> parties= service.getLatestParties();
//                return "latestParties";
//    }
//
//
//    /*
//    * ref: https://www.baeldung.com/spring-mvc-and-the-modelattribute-annotation
//     */
//    @PostMapping("/update")
//    public String updateParty(
//
//            @ModelAttribute Party party,
//           RedirectAttributes redirectAttributes
//    ) {
//        service.updateParty(party);
//        int id = service.getPartyById( party.getParty()).getParty();
//        redirectAttributes.addAttribute("id", id);
//        return "redirect:/party/getLatestParties";
//    }
//
//    @GetMapping("/delete")
//    public String deleteParty(
//            @RequestParam Integer partyId,
//            RedirectAttributes  redirectAttributes
//    ) {
//        try {
//            service.deleteParty(partyId);
//
//            redirectAttributes.addAttribute("message", "party with id: '" + id + "'");
//        } catch (Exception ex) {
//            redirectAttributes.addAttribute("message", ex.getMessage());
//        }
//        return "redirect:/party/getLatestParties";
//    }
//
//    }
//
//
//
//
//
//
//
//
//
//
//
