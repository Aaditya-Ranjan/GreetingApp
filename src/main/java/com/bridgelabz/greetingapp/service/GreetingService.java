package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import com.bridgelabz.greetingapp.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GreetingService implements IGreetingService {

    @Autowired
    private GreetingRepository greetingRepository;

    @Override
    public Greeting getGreeting() {
        return new Greeting("Hello World");
    }

    // UC3 + UC4: Build smart message and save to repository
    @Override
    public Greeting saveGreeting(GreetingDTO dto) {
        String message;
        boolean hasFirst = dto.getFirstName() != null && !dto.getFirstName().isBlank();
        boolean hasLast  = dto.getLastName()  != null && !dto.getLastName().isBlank();

        if (hasFirst && hasLast) {
            message = "Hello " + dto.getFirstName() + " " + dto.getLastName() + "!";
        } else if (hasFirst) {
            message = "Hello " + dto.getFirstName() + "!";
        } else if (hasLast) {
            message = "Hello " + dto.getLastName() + "!";
        } else {
            message = "Hello World";
        }

        Greeting greeting = new Greeting(message);
        return greetingRepository.save(greeting);
    }
}
