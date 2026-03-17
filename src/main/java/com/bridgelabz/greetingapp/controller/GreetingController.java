package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import com.bridgelabz.greetingapp.service.IGreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    @Autowired
    private IGreetingService greetingService;

    // UC1 & UC2
    @GetMapping
    public Greeting greeting() {
        return greetingService.getGreeting();
    }

    // UC3 & UC4
    @PostMapping
    public Greeting saveGreeting(@RequestBody GreetingDTO dto) {
        return greetingService.saveGreeting(dto);
    }

    // UC5: curl localhost:8080/greeting/1 -w "\n"
    @GetMapping("/{id}")
    public Greeting findGreetingById(@PathVariable long id) {
        return greetingService.findGreetingById(id);
    }
}
