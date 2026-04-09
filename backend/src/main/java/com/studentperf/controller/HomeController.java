package com.studentperf.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "message", "Student Performance backend is running.",
                "apiBase", "/api",
                "frontendHint", "Open the frontend dev server URL to use the app UI."
        );
    }
}
