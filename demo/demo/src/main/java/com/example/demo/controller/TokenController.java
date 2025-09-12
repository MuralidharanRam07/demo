package com.example.demo.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class TokenController {

    @PostMapping("/token")
    public ResponseEntity<?> getToken(@RequestParam String username,
                                      @RequestParam String password) {

        // Keycloak token URL
        String url = "http://localhost:8080/realms/myrealm/protocol/openid-connect/token";

        // Request body
        Map<String, String> body = new LinkedHashMap<>();
        body.put("client_id", "spring-app");       
        body.put("client_secret", "8zIOsyPwkZkaGjA1dUxIAOTtZzo3Q4oq");
        body.put("username", username);
        body.put("password", password);
        body.put("grant_type", "password");

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

        // Call Keycloak
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

        return ResponseEntity.ok(response.getBody());
    }
}
