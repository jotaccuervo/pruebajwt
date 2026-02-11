package com.example.demoJWT.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class HelloController {

    @GetMapping("/hello")
    @PreAuthorize("hasRole('USER')")
    public String hello(){
        return "Hola usuario User estas logueado";
    }
    
    
}
