package com.example.FHIR_Connected_Healthcares_Apps.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for tools like Postman
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/patients/**").permitAll() // Allow all patient APIs
                .anyRequest().authenticated() // Other requests require authentication
            )
            .httpBasic(Customizer.withDefaults()); // Basic Auth (optional, can switch to JWT)

        return http.build();
    }
}
