package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewController {
    
    @GetMapping("/greet")
    public String sayGreet(){
        return "Greetings from NewController on this auspacious occasion of New Year: 2026!!";
    }
    
}
