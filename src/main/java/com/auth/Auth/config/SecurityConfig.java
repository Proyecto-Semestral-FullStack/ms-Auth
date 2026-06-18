package com.auth.Auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())                          // desactiva CSRF (APIs REST)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))  // sin sesiones
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()                          // TODO público, el Gateway es el guardián
                )
                .formLogin(form -> form.disable())                    // desactiva el formulario de login HTML
                .httpBasic(basic -> basic.disable());                 // desactiva autenticación básica

        return http.build();
    }

}
