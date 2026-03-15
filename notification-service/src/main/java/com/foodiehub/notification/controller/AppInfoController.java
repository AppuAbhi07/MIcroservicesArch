package com.foodiehub.notification.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AppInfoController {
    @Value("${app.welcome.message:Hello from local config}") private String welcomeMessage;
    @GetMapping("/info") public Map<String,String> info() { return Map.of("message", welcomeMessage); }
}
