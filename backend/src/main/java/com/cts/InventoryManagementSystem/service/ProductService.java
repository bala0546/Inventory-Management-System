package com.cts.InventoryManagementSystem.service;

import com.cts.InventoryManagementSystem.dto.ProductDTO;
import com.cts.InventoryManagementSystem.dto.Response;

public interface ProductService {
    // Removed MultipartFile imageFile
    Response saveProduct(ProductDTO productDTO);

    // Removed MultipartFile imageFile
    Response updateProduct(ProductDTO productDTO);

    Response getAllProducts();
    Response getProductById(Long id);
    Response deleteProduct(Long id);
    Response findProductByName(String name);
}