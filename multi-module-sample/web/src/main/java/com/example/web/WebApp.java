package com.example.web;

import com.example.api.GreetingFacade;

public class WebApp {
    public static void main(String[] args) {
        GreetingFacade facade = new GreetingFacade();
        System.out.println(facade.greetingFor("Web"));
    }
}
