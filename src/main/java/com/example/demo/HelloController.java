package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello Spring Boot! Aplicação rodando!";
    }

    @GetMapping("/api/teste")
    public String teste() {
        return "Endpoint de teste funcionando!";
    }
}