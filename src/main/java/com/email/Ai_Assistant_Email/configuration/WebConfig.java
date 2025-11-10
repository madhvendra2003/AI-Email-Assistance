package com.email.Ai_Assistant_Email.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        // This configures CORS for your entire API
        registry.addMapping("/api/**") // Apply to all routes starting with /api
                .allowedOrigins("https://mail.google.com") // The origin that is allowed
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allows POST and the preflight "OPTIONS"
                .allowedHeaders("*")    // Allow all headers
                .allowCredentials(true); // Allow credentials (like cookies) if needed
    }
}
