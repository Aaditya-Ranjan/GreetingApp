package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.model.GreetingDTO;
import java.util.List;

public interface IGreetingService {
    Greeting getGreeting();
    Greeting saveGreeting(GreetingDTO dto);
    Greeting findGreetingById(long id);
    List<Greeting> listAllGreetings();
    Greeting editGreeting(long id, Greeting greeting);
    String deleteGreeting(long id);
}
