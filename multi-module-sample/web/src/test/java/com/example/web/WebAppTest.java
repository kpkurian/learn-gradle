package com.example.web;

import com.example.api.GreetingFacade;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WebAppTest {
    @Test
    void webModuleCanUseApiModule() {
        GreetingFacade facade = new GreetingFacade();
        assertEquals("Hello, Web from core!", facade.greetingFor("Web"));
    }
}
