package com.portal.internships.service.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

// Yeh ek proper entity nahi hai, bas user ki ID store karne ke liye hai.
// Iske liye alag se table nahi banegi.
@Data
@Embeddable // Isse hum is class ko doosri entity (Application) ke andar use kar sakte hain
public class User {
    private Long userId;
}