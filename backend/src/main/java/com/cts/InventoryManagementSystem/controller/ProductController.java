package com.cts.InventoryManagementSystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.InventoryManagementSystem.dto.ProductDTO;
import com.cts.InventoryManagementSystem.dto.Response;
import com.cts.InventoryManagementSystem.service.ProductService;



@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	// 🚀 Changed to use @RequestBody and ProductDTO for JSON submission
    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> saveProduct(@RequestBody ProductDTO productDTO) {
        // The DTO now contains: name, stockQuantity, price, categoryId
        System.out.println(productDTO);
        return ResponseEntity.ok(productService.saveProduct(productDTO));
    }

    // 🔄 Changed to use @RequestBody and ProductDTO for JSON submission
    @PutMapping("/update")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> updateProduct(@RequestBody ProductDTO productDTO) {
        // The DTO now contains: productId (needed for update), name, stockQuantity, price, categoryId
        return ResponseEntity.ok(productService.updateProduct(productDTO));
    }

    @GetMapping("/all")
    public ResponseEntity<Response> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<Response> getProductByName(@PathVariable String name)
    {
    	return ResponseEntity.ok(productService.findProductByName(name));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> deleteProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.deleteProduct(id));
    }
}