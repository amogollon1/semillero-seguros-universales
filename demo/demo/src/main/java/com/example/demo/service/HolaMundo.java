package com.example.demo.service;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HolaMundo {

    @GetMapping("/")
    public String holaMundo() {
        return "¡Hola Mundo soy Spring Boot!";
    }
}