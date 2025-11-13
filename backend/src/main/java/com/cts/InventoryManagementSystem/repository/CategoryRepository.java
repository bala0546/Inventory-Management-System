package com.cts.InventoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.InventoryManagementSystem.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
