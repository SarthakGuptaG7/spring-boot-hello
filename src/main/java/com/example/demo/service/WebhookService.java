package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void executeWebhookSequence() {
        String loginUrl = "https://dummyjson.com/auth/login";
        String testUrl = "https://dummyjson.com/test";

        // 1. Calling webhook
        System.out.println("Calling webhook");
        LoginRequest loginRequest = new LoginRequest("emilys", "emilyspass");
        
        LoginResponse loginResponse = restTemplate.postForObject(loginUrl, loginRequest, LoginResponse.class);

        if (loginResponse != null && loginResponse.getAccessToken() != null) {
            String token = loginResponse.getAccessToken();
            System.out.println("Token received");

            // 2. Second API call
            System.out.println("Second API called");
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(token);
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> response = restTemplate.exchange(testUrl, HttpMethod.GET, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("Success response");
            }
        }
    }
}
