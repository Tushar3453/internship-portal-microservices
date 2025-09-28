package com.portal.frontend.cli;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class CliFrontendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CliFrontendApplication.class, args);
    }

    @Bean // Yeh Spring ko batata hai ki RestTemplate ka ek manageable object banao
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}