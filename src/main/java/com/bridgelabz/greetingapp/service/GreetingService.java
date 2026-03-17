package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import com.bridgelabz.greetingapp.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GreetingService implements IGreetingService {

    @Autowired
    private GreetingRepository greetingRepository;

    @Override
    public Greeting getGreeting() { return new Greeting("Hello World"); }

    @Override
    public Greeting saveGreeting(GreetingDTO dto) {
        String message;
        boolean hasFirst = dto.getFirstName() != null && !dto.getFirstName().isBlank();
        boolean hasLast  = dto.getLastName()  != null && !dto.getLastName().isBlank();
        if (hasFirst && hasLast)      message = "Hello " + dto.getFirstName() + " " + dto.getLastName() + "!";
        else if (hasFirst)            message = "Hello " + dto.getFirstName() + "!";
        else if (hasLast)             message = "Hello " + dto.getLastName() + "!";
        else                          message = "Hello World";
        return greetingRepository.save(new Greeting(message));
    }

    @Override
    public Greeting findGreetingById(long id) {
        return greetingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting not found with id: " + id));
    }

    @Override
    public List<Greeting> listAllGreetings() { return greetingRepository.findAll(); }

    @Override
    public Greeting editGreeting(long id, Greeting updatedGreeting) {
        Greeting existing = greetingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting not found with id: " + id));
        existing.setMessage(updatedGreeting.getMessage());
        return greetingRepository.save(existing);
    }

    // UC8: Delete greeting
    @Override
    public String deleteGreeting(long id) {
        greetingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting not found with id: " + id));
        greetingRepository.deleteById(id);
        return "Greeting with id " + id + " deleted successfully!";
    }
}
