package com.cts.InventoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.InventoryManagementSystem.entity.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Used for strict unique checks (email and mobileNumber have UNIQUE constraints in the Entity)
    Optional<Supplier> findByEmail(String email);
    Optional<Supplier> findByMobileNumber(String mobileNumber);

    // Used for checking if a supplier name already exists (as requested)
    List<Supplier> findByName(String name);
}