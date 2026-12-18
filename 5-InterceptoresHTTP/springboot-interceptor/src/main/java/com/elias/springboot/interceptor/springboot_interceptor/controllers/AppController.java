package com.elias.springboot.interceptor.springboot_interceptor.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class AppController {

    @GetMapping("/foo")
    public Map<String, String> foo() {
        return Collections.singletonMap("Message", "HandlerFooController");
    }

    @GetMapping("/bar")
    public Map<String, String> bar() {
        return Collections.singletonMap("Message", "HandlerBarController");

    }

    @GetMapping("/baz")
    public Map<String, String> baz() {
        return Collections.singletonMap("Message", "HandlerbazController");
    }

}
