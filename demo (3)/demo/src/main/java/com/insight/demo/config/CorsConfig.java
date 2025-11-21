package com.insight.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        // Use allowedOriginPatterns para Spring 6+ (funciona igual ao allowedOrigins)
                        .allowedOriginPatterns("http://127.0.0.1:5500", "http://localhost:5500")
                        // Inclua PATCH
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                        // Libere qualquer header enviado pelo fetch (inclui Content-Type, Authorization etc.)
                        .allowedHeaders("*")
                        // Se não usa cookies/sessão, deixe false mesmo
                        .allowCredentials(false)
                        // Evita preflight constante
                        .maxAge(3600);
            }
        };
    }
}

