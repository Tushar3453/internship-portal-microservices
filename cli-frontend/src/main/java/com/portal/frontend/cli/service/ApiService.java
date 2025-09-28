package com.portal.frontend.cli.service;

import com.portal.frontend.cli.dto.InternshipDTO;
import com.portal.frontend.cli.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

@Service
public class ApiService {

    @Autowired
    private RestTemplate restTemplate;

    // Backend microservices ke URLs
    private final String USER_SERVICE_URL = "http://localhost:8081/api/users";
    private final String INTERNSHIP_SERVICE_URL = "http://localhost:8082/api/internships";

    public UserDTO login(String username, String password) {
        Map<String, String> request = new HashMap<>();
        request.put("username", username);
        request.put("password", password);
        try {
            // postForObject seedha body return karta hai
            return restTemplate.postForObject(USER_SERVICE_URL + "/login", request, UserDTO.class);
        } catch (HttpClientErrorException e) {
            System.err.println("API Error: Login failed! " + e.getResponseBodyAsString());
            return null;
        }
    }

    public void register(String fullName, String username, String password) {
        Map<String, String> request = new HashMap<>();
        request.put("fullName", fullName);
        request.put("username", username);
        request.put("password", password);
        try {
            String response = restTemplate.postForObject(USER_SERVICE_URL + "/register", request, String.class);
            System.out.println("-> Server Response: " + response);
        } catch (HttpClientErrorException e) {
            System.err.println("API Error: Registration failed! " + e.getResponseBodyAsString());
        }
    }

    public List<InternshipDTO> getAllInternships() {
        try {
            // getForObject seedha body return karta hai
            InternshipDTO[] internships = restTemplate.getForObject(INTERNSHIP_SERVICE_URL, InternshipDTO[].class);
            return internships != null ? Arrays.asList(internships) : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.err.println("API Error: Could not fetch internships! " + e.getResponseBodyAsString());
            return Collections.emptyList();
        }
    }

    public void applyForInternship(long userId, long internshipId) {
        // Apply karne ke liye humein userId aur internshipId bhejna hoga
        Map<String, Long> request = new HashMap<>();
        request.put("userId", userId);
        request.put("internshipId", internshipId);
        try {
            String response = restTemplate.postForObject(INTERNSHIP_SERVICE_URL + "/apply", request, String.class);
            System.out.println("-> Server Response: " + response);
        } catch (HttpClientErrorException e) {
            System.err.println("API Error: Failed to apply! " + e.getResponseBodyAsString());
        }
    }

    public List<InternshipDTO> getAppliedInternships(long userId) {
        try {
            // URL mein userId bhejna hoga
            String url = INTERNSHIP_SERVICE_URL + "/applied/" + userId;
            InternshipDTO[] internships = restTemplate.getForObject(url, InternshipDTO[].class);
            return internships != null ? Arrays.asList(internships) : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.err.println("API Error: Could not fetch applied internships! " + e.getResponseBodyAsString());
            return Collections.emptyList();
        }
    }
}