package com.portal.frontend.cli.dto;

import lombok.Data;

@Data
public class InternshipDTO {
    private Long id;
    private String title;
    private String company;
    private String description;
}