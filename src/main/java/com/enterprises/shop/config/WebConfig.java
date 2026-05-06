package com.enterprises.shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class WebConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        
        // Allow credentials (cookies, authorization headers)
        config.setAllowCredentials(true);
        
        // Allowed origins - from environment variable or default to localhost
        String allowedOrigins = System.getenv().getOrDefault("ALLOWED_ORIGINS", 
            "http://localhost:4200,http://127.0.0.1:4200");
        
        config.setAllowedOrigins(Arrays.asList(allowedOrigins.split(",")));
        
        // Allowed methods
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        
        // Allowed headers
        config.setAllowedHeaders(Arrays.asList("*"));
        
        // Exposed headers (if needed)
        config.setExposedHeaders(Arrays.asList("Content-Disposition"));
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}
