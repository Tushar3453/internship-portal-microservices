package com.portal.internships.service.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "internships")
public class Internship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String company;
    private String description;
}