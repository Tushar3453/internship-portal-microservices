package com.portal.internships.service.controller;

import com.portal.internships.service.model.Internship;
import com.portal.internships.service.service.InternshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/internships")
public class InternshipController {

    @Autowired
    private InternshipService internshipService;

    // Saari internships list karne ke liye endpoint
    @GetMapping
    public ResponseEntity<List<Internship>> getAllInternships() {
        return ResponseEntity.ok(internshipService.getAllInternships());
    }

    // Internship ke liye apply karne ka endpoint
    @PostMapping("/apply")
    public ResponseEntity<String> applyForInternship(@RequestBody Map<String, Long> request) {
        try {
            Long userId = request.get("userId");
            Long internshipId = request.get("internshipId");
            internshipService.apply(userId, internshipId);
            return new ResponseEntity<>("Successfully applied for internship!", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Ek user ki saari applied internships dekhne ke liye endpoint
    @GetMapping("/applied/{userId}")
    public ResponseEntity<?> getAppliedInternships(@PathVariable Long userId) {
        try {
            List<Internship> internships = internshipService.getAppliedInternships(userId);
            return ResponseEntity.ok(internships);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}