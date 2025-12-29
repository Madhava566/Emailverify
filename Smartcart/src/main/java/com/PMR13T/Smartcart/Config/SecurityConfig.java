package com.PMR13T.Smartcart.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // CSRF must be disabled for POST requests without a token
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/api/users/register",
                    "/api/users/login/email/request-otp",
                    "/api/users/login/email/verify-otp",
                    "/auth/send-otp",
                    "/auth/verify-otp",
                    "/send-otp",
                    "/api/users/phone/**",
                    "/api/users/email/**",
                    "/api/users/username/**",
                    "/api/users/{id}"
                ).permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic(httpBasic -> httpBasic.disable()) // Disable basic auth
            .formLogin(formLogin -> formLogin.disable()); // Disable login page

        return http.build();
    }
}
