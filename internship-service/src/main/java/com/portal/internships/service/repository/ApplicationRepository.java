package com.portal.internships.service.repository;

import com.portal.internships.service.model.Application;
import com.portal.internships.service.model.Internship;
import com.portal.internships.service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    // Custom query methods
    List<Application> findByUser_UserId(Long userId);
    boolean existsByUser_UserIdAndInternship(Long userId, Internship internship);
}