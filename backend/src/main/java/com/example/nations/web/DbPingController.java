package com.example.nations.web;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DbPingController {
    private final JdbcTemplate jdbc;

    public DbPingController(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @GetMapping("/api/db/ping")
    public Map<String, Object> ping() {
        Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
        Integer countries = jdbc.queryForObject("SELECT COUNT(*) FROM countries", Integer.class);
        return Map.of("db", one, "countries", countries);
    }
}
