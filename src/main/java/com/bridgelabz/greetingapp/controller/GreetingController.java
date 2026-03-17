package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.model.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    // UC1: curl localhost:8080/greeting -w "\n"
    // Returns JSON: {"id":1,"message":"Hello World"}
    @GetMapping
    public Greeting greeting() {
        return new Greeting(1, "Hello World");
    }
}
