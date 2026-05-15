package com.example.SpringDataJPA.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityBeansConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user1 = User.withUsername("reader")
                .password("{noop}read123").
                roles("READ")
                .build();

        UserDetails user2 = User.withUsername("writer")
                .password("{noop}write456").
                roles("WRITE")
                .build();

        UserDetails user3 = User.withUsername("deleter")
                .password("{noop}delete789").
                roles("DELETE")
                .build();

        UserDetails user4 = User.withUsername("multi")
                .password("{noop}multi12345").
                roles("WRITE", "DELETE")
                .build();

        return new InMemoryUserDetailsManager(user1, user2, user3, user4);
    }
}
