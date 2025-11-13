package com.cts.InventoryManagementSystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.cts.InventoryManagementSystem.enums.TransactionStatus;
import com.cts.InventoryManagementSystem.enums.TransactionType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
// import lombok.Builder; // Removed Lombok annotation for manual implementation

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Field declarations moved here for logical grouping
    private Integer totalProducts;
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String description;

    private LocalDateTime updatedAt;

    // Final field initialized on object creation
    private final LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    // --- Constructors ---

    // Private constructor used by the Builder
    private Transaction(Builder builder) {
        this.id = builder.id;
        this.totalProducts = builder.totalProducts;
        this.totalPrice = builder.totalPrice;
        this.transactionType = builder.transactionType;
        this.status = builder.status;
        this.description = builder.description;
        this.updatedAt = builder.updatedAt;
        this.user = builder.user;
        this.product = builder.product;
        this.supplier = builder.supplier;
        this.createdAt = LocalDateTime.now(); // Initialize final field
    }

    // Default no-args constructor for JPA/Hibernate
    public Transaction() {
        this.createdAt = LocalDateTime.now(); // Initialize final field
    }

    // --- Static Builder Factory Method ---

    public static Builder builder() {
        return new Builder();
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Integer totalProducts) {
        this.totalProducts = totalProducts;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", totalProducts=" + totalProducts +
                ", totalPrice=" + totalPrice +
                ", transactionType=" + transactionType +
                ", status=" + status +
                ", description='" + description + '\'' +
                ", updatedAt=" + updatedAt +
                ", createdAt=" + createdAt +
                '}';
    }


    // --- Static Nested Builder Class ---

    public static class Builder {
        private Long id;
        private Integer totalProducts;
        private BigDecimal totalPrice;
        private TransactionType transactionType;
        private TransactionStatus status;
        private String description;
        private LocalDateTime updatedAt;
        private User user;
        private Product product;
        private Supplier supplier;

        private Builder() {} // Private constructor for the Builder

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder totalProducts(Integer totalProducts) {
            this.totalProducts = totalProducts;
            return this;
        }

        public Builder totalPrice(BigDecimal totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }

        public Builder transactionType(TransactionType transactionType) {
            this.transactionType = transactionType;
            return this;
        }

        public Builder status(TransactionStatus status) {
            this.status = status;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Builder user(User user) {
            this.user = user;
            return this;
        }

        public Builder product(Product product) {
            this.product = product;
            return this;
        }

        public Builder supplier(Supplier supplier) {
            this.supplier = supplier;
            return this;
        }

        public Transaction build() {
            // Add any necessary validation logic here before creating the object
            return new Transaction(this);
        }
    }
}