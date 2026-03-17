package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import com.bridgelabz.greetingapp.service.IGreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    @Autowired
    private IGreetingService greetingService;

    // UC1 & UC2: curl localhost:8080/greeting -w "\n"
    @GetMapping
    public Greeting greeting() {
        return greetingService.getGreeting();
    }

    // UC3 & UC4: curl -X POST -H "Content-Type: application/json"
    //            -d '{"firstName":"Mark","lastName":"Taylor"}'
    //            http://localhost:8080/greeting -w "\n"
    @PostMapping
    public Greeting saveGreeting(@RequestBody GreetingDTO dto) {
        return greetingService.saveGreeting(dto);
    }
}
