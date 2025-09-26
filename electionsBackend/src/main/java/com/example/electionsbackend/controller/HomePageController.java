package com.example.electionsbackend.controller;


import com.example.electionsbackend.model.Party;
import com.example.electionsbackend.service.serviceInterface.IPartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/party")
public class HomePageController {

    @Autowired
    private IPartyService service;



    @GetMapping("/")
    public String showHomePage() {
        return "homePage";
    }

    /*
     *
     * @ModelAttribute is an annotation that binds a method parameter or method
     return value to a named model attribute, and then it exposes it to a web view
     */

    @PostMapping("/save")
    public String saveParty(
            @ModelAttribute Party party,
            Model model
    ) {
        service.saveParty(party);
        int id = service.saveParty(party).getParty();
        return "homePage";
    }










}
