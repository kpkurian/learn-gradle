package com.example.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingFacadeTest {
    @Test
    void facadeDelegatesToCore() {
        GreetingFacade facade = new GreetingFacade();
        assertEquals("Hello, API from core!", facade.greetingFor("API"));
    }
}
