package com.cursoaws.assurance_aws_lab.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "UP");
        body.put("appName", "Curso AWS Assurance");
        body.put("appVersion", "1.0");
        body.put("timestamp", Instant.now().toString());
        return ResponseEntity.ok(body);
    }
}
