package com.ai4bharat.revision.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "AI for Bharat Revision Engine is running 🚀";
    }
}

