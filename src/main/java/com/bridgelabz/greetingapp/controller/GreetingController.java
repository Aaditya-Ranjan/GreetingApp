package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import com.bridgelabz.greetingapp.service.IGreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    @Autowired
    private IGreetingService greetingService;

    @GetMapping
    public Greeting greeting() { return greetingService.getGreeting(); }

    @PostMapping
    public Greeting saveGreeting(@RequestBody GreetingDTO dto) { return greetingService.saveGreeting(dto); }

    @GetMapping("/{id}")
    public Greeting findGreetingById(@PathVariable long id) { return greetingService.findGreetingById(id); }

    // UC6: curl localhost:8080/greetings -w "\n"
    @GetMapping("/all")
    public List<Greeting> listAllGreetings() { return greetingService.listAllGreetings(); }
}
