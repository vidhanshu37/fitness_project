package com.pr_reviewer.userservice.repository;

import com.pr_reviewer.userservice.models.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Boolean existsByEmail(String email);

    Boolean existsByKeycloakId(String keycloakId);

    User findByEmail(@NotBlank(message = "Email is mandatory") @Email(message = "Email should be valid") String email);
}
