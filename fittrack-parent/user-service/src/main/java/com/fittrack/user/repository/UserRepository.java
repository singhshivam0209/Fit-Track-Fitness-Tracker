package com.fittrack.user.repository;

import com.fittrack.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // Ye naya import hai
import java.util.Optional;

@Repository // Isse IntelliJ ko tasalli mil jayegi
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);
}