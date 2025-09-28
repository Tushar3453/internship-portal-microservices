package com.portal.internships.service.service;

import com.portal.internships.service.model.Application;
import com.portal.internships.service.model.Internship;
import com.portal.internships.service.model.User;
import com.portal.internships.service.repository.ApplicationRepository;
import com.portal.internships.service.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InternshipService {
    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private ApplicationRepository applicationRepository;
    
    // Note: Humne abhi RestTemplate add nahi kiya hai, 
    // pehle hum logic banayenge, phir inter-service communication add karenge.

    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    @Transactional
    public Application apply(Long userId, Long internshipId) throws Exception {
        // Step 1: Check karo ki internship exist karti hai
        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new Exception("Internship with ID " + internshipId + " not found."));

        // Step 2: Check karo ki user ne pehle se apply toh nahi kiya
        if (applicationRepository.existsByUser_UserIdAndInternship(userId, internship)) {
            throw new Exception("You have already applied for this internship.");
        }

        // Step 3: Nayi application create karo aur save karo
        User user = new User();
        user.setUserId(userId);

        Application application = new Application();
        application.setUser(user);
        application.setInternship(internship);
        application.setApplicationDate(LocalDate.now());
        return applicationRepository.save(application);
    }

    public List<Internship> getAppliedInternships(Long userId) {
        return applicationRepository.findByUser_UserId(userId).stream()
                .map(Application::getInternship)
                .collect(Collectors.toList());
    }
}