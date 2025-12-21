package com.example.organ_matching_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SecurityConfig {   // ❗ removed `public`

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll()   // allow all APIs
            )
            .formLogin(form -> form.disable())        // disable login page
            .httpBasic(httpBasic -> httpBasic.disable()); // disable basic auth

        return http.build();
    }
}
