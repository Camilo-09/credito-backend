package com.fya.creditos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors() // 👈 habilita el CORS definido en CorsConfig
            .and()
            .csrf().disable() // desactiva CSRF solo para desarrollo
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/**").permitAll() // 👈 permite el acceso al API
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
