package com.example.app;

import com.example.api.GreetingFacade;

public class App {
    public static void main(String[] args) {
        GreetingFacade facade = new GreetingFacade();
        System.out.println(facade.greetingFor("Gradle"));
    }
}
