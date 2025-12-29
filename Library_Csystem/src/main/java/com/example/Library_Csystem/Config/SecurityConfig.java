package com.example.Library_Csystem.Config;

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
            .csrf(csrf -> csrf.disable()) // Disable CSRF for REST APIs
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/api/users/**",
                    "/api/products/**",
                    "/api/orders/**",
                    "/api/payments/**",
                    "/api/shipping/**",
                    "/api/carts/**",
                    "/swagger-ui/**",       // Allow Swagger UI if used
                    "/v3/api-docs/**",      // Swagger/OpenAPI docs
                    "/h2-console/**",       // Allow H2 console (optional)
                    "/error"                // Allow Spring Boot default error page
                ).permitAll()
                .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll() // CORS Preflight
                .anyRequest().authenticated() // Everything else is protected
            )
            .httpBasic(Customizer.withDefaults()) // Basic Auth
            .headers(headers -> headers.frameOptions().disable()); // Enable H2 Console (optional)

        return http.build();
    }
}
