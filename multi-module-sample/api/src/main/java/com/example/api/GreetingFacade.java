package com.example.api;

import com.example.core.GreetingService;

public class GreetingFacade {
    private final GreetingService greetingService = new GreetingService();

    public String greetingFor(String name) {
        return greetingService.greeting(name);
    }
}
