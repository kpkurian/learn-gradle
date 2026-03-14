package com.example.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    @Test
    void greetingReturnsExpectedText() {
        GreetingService service = new GreetingService();
        assertEquals("Hello, Gradle from core!", service.greeting("Gradle"));
    }
}
