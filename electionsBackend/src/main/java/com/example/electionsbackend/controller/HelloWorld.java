package com.example.electionsbackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {
    public static String HelloWorld() {
        String helloWorld = "Hello World";
        return helloWorld;
    }

    @GetMapping("/")
    public static String getInstance() {
        return HelloWorld();
    }
}
