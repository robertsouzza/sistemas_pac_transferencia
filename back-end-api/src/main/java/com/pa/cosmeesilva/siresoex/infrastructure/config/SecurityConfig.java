package com.pa.cosmeesilva.siresoex.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Define o BCrypt como o algoritmo de força para hash de senhas
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desabilitado para facilitar os testes via Postman/Swagger
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Por enquanto, liberamos todos os endpoints
            )
            .headers(headers -> headers.frameOptions(frame -> frame.disable())); // Útil caso use H2 ou iframes

        return http.build();
    }

}
