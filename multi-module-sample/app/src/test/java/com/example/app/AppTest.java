package com.example.app;

import com.example.api.GreetingFacade;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void appCanUseApiModule() {
        GreetingFacade facade = new GreetingFacade();
        assertEquals("Hello, App from core!", facade.greetingFor("App"));
    }
}
