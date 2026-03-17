package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import org.springframework.stereotype.Service;

@Service
public class GreetingService implements IGreetingService {

    @Override
    public Greeting getGreeting() {
        return new Greeting(1, "Hello World");
    }

    // UC3: Smart greeting based on what user provides
    @Override
    public Greeting getSmartGreeting(GreetingDTO dto) {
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
        return new Greeting(1, message);
    }
}
