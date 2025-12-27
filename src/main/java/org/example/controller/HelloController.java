package org.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Read environment variable or default to "local"
    @Value("${app.env:local}")
    private String env;

    // Simple hello endpoint
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Cloud Ready App!";
    }

    // Endpoint showing environment
    @GetMapping("/env")
    public String environment() {
        return "Environment: " + env;
    }
}
