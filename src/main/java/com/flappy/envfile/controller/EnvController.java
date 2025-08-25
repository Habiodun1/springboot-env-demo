package com.flappy.envfile.controller;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class EnvController {

    private final Dotenv dotenv = Dotenv.load();

    @GetMapping("/env")
    public Map<String, String> showEnv() {
        return Map.of(
                "greeting", dotenv.get("APP_GREETING", "Default Greeting"),
                "dbUser", dotenv.get("DB_USER", "no-user"),
                "dbPass", dotenv.get("DB_PASS", "no-pass"),
                "closing", dotenv.get("DB_CLOSING","bye-bye")
        );
    }
}
