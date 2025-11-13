package com.cts.InventoryManagementSystem.repository;

import java.util.List; // 🚨 Import List

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.InventoryManagementSystem.entity.Product;
import com.cts.InventoryManagementSystem.exceptions.NotFoundException;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // 🚨 FIX: Change return type to List<Product> to handle multiple matches.
    List<Product> findByName(String name)throws NotFoundException;
}