package com.example.electionsbackend.controller;


import com.example.electionsbackend.service.serviceInterface.IPartyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
}
