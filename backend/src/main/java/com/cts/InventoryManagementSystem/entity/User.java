package com.cts.InventoryManagementSystem.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.cts.InventoryManagementSystem.enums.UserRole;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;


	@NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Phone Number is required")
    @Column(name = "phone_number")
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @OneToMany(mappedBy = "user")
    private List<Transaction> transactions;

    // Use a final field initialized on creation for 'createdAt'
    @Column(name = "created_at")
    private final LocalDateTime createdAt;

    
    public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}


    // 1. Private constructor to enforce object creation via the Builder
    private User(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.password = builder.password;
        this.phoneNumber = builder.phoneNumber;
        this.role = builder.role;
        this.transactions = builder.transactions;
        // Initialize the final field
        this.createdAt = LocalDateTime.now(); 
    }

    // 2. Static method to get a new Builder instance
    public static Builder builder() {
        return new Builder();
    }

    // Default no-args constructor for JPA/Hibernate
    public User() {
        this.createdAt = LocalDateTime.now();
    }


    // Getters only (to keep the object immutable after creation)
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public UserRole getRole() {
        return role;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", role=" + role +
                ", createdAt=" + createdAt +
                '}';
    }


    // 3. Static nested Builder class
    public static class Builder {
        private Long id;
        private String name;
        private String email;
        private String password;
        private String phoneNumber;
        private UserRole role;
        private List<Transaction> transactions;

        // Private constructor for the Builder itself
        private Builder() {}

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder role(UserRole role) {
            this.role = role;
            return this;
        }

        public Builder transactions(List<Transaction> transactions) {
            this.transactions = transactions;
            return this;
        }

        // 4. Build method to create the final User object
        public User build() {
            // Optional: Add validation logic here before creating the User object
            if (this.name == null || this.email == null || this.password == null || this.phoneNumber == null) {
                throw new IllegalStateException("Name, Email, Password, and Phone Number are mandatory fields.");
            }
            return new User(this);
        }
    }
}