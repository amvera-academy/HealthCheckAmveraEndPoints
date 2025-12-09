package ru.avishgreen.healthcheckamveraendpoints.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/")

public class HealthCheckController {
    @GetMapping("/healthcheck")
    public String index() {
        return "health OK";
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}