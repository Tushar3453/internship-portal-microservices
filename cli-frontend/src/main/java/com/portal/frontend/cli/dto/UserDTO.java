package com.portal.frontend.cli.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String fullName;
    private String username;
    // Password yahan nahi rakhenge kyunki API se password wapas nahi aata
}