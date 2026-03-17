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

    // UC1 & UC2: curl localhost:8080/greeting -w "\n"
    @GetMapping
    public Greeting greeting() { return greetingService.getGreeting(); }

    // UC3 & UC4: curl -X POST -H "Content-Type: application/json"
    //            -d '{"firstName":"Mark","lastName":"Taylor"}'
    //            http://localhost:8080/greeting -w "\n"
    @PostMapping
    public Greeting saveGreeting(@RequestBody GreetingDTO dto) { return greetingService.saveGreeting(dto); }

    // UC5: curl localhost:8080/greeting/1 -w "\n"
    @GetMapping("/{id}")
    public Greeting findGreetingById(@PathVariable long id) { return greetingService.findGreetingById(id); }

    // UC6: curl localhost:8080/greeting/all -w "\n"
    @GetMapping("/all")
    public List<Greeting> listAllGreetings() { return greetingService.listAllGreetings(); }

    // UC7: curl -X PUT -H "Content-Type: application/json"
    //      -d '{"message":"Hello Updated!"}' http://localhost:8080/greeting/1 -w "\n"
    @PutMapping("/{id}")
    public Greeting editGreeting(@PathVariable long id, @RequestBody Greeting greeting) {
        return greetingService.editGreeting(id, greeting);
    }

    // UC8: curl -X DELETE localhost:8080/greeting/1 -w "\n"
    @DeleteMapping("/{id}")
    public String deleteGreeting(@PathVariable long id) {
        return greetingService.deleteGreeting(id);
    }
}
