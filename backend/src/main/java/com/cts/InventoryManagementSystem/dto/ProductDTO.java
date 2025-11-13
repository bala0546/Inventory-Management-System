package com.cts.InventoryManagementSystem.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
// java.time.LocalDateTime import removed


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDTO {

    private Long id;
    private Long productId; // Used for update operations
    private Long categoryId;

    public ProductDTO(Long id, Long productId, Long categoryId, String name, BigDecimal price, Integer stockQuantity) {
		super();
		this.id = id;
		this.productId = productId;
		this.categoryId = categoryId;
		this.name = name;
		this.price = price;
		this.stockQuantity = stockQuantity;
	}
    public ProductDTO() {
  		
  	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(Integer stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	private String name;

    private BigDecimal price;

    private Integer stockQuantity;

    // 🗑️ Removed: sku, description, imageUrl, supplierId, expiryDate, updatedAt, createdAt
}
