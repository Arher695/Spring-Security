package com.example.SpringDataJPA.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SecureController {

    @Secured("ROLE_READ") // только ROLE_READ (через @Secured)
    @GetMapping("/secure/read")
    public Map<String, Object> readData(Authentication authentication) {
        return Map.of(
                "message", "You have READ access",
                "user", authentication.getName(),
                "roles", authentication.getAuthorities()
        );
    }

    @RolesAllowed("ROLE_WRITE") // только ROLE_WRITE (через @RolesAllowed — JSR-250)
    @GetMapping("/secure/write")
    public Map<String, Object> writeDate(Authentication authentication) {
        return Map.of(
                "message", " You have WRITE access",
                "user", authentication.getName()
        );
    }

    @PreAuthorize("hasRole('ROLE_WRITE') or hasRole('ROLE_DELETE')") // WRITE или DELETE (через @PreAuthorize)
    @GetMapping("/secure/write_or_delete")
    public Map<String, Object> deleteOrWrite(Authentication authentication) {
        return Map.of(
                "message", "You have WRITE or DELETE access",
                "user", authentication.getName()
        );
    }

    // Проверка: username из параметра == текущий аутентифицированный пользователь
    @PreAuthorize("#username == authentication.principal.name")
    @GetMapping("/secure/profile")
    public Map<String, Object> userProfile(@RequestParam String username) {
        return Map.of(
                "message", "This is your private profile",
                "username", username
        );

    }
}
