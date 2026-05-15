package com.example.SpringDataJPA.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Включаем метод-секьюрити
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auths -> auths
                        .requestMatchers("/persons").permitAll() // Доступ без авторизации
                        .anyRequest().authenticated()) // Все остальные — только после входа
                .formLogin(AbstractAuthenticationFilterConfigurer::permitAll) // Разрешить форму логина всем
                .logout(LogoutConfigurer::permitAll);
        return http.build();
    }
}
