package com.cts.InventoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.InventoryManagementSystem.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Existing: Find user by email
    Optional<User> findByEmail(String email);

    // 🆕 New: Find user by phone number (if unique)
    Optional<User> findByPhoneNumber(String phoneNumber);
}