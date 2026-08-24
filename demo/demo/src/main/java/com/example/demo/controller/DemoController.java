package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Hello from github scm";
    }

    @GetMapping("/greeting")
    public String greeting() {
        return "Hello from github scm";
    }

    @GetMapping("/getAll")
    public String getAll() {
        return "Fetching all records";
    }
}