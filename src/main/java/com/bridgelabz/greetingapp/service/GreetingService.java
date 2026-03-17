package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import org.springframework.stereotype.Service;

@Service
public class GreetingService implements IGreetingService {

    @Override
    public Greeting getGreeting() {
        return new Greeting(1, "Hello World");
    }
}
