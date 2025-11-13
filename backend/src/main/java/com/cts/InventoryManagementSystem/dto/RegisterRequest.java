package com.cts.InventoryManagementSystem.dto;

import com.cts.InventoryManagementSystem.enums.UserRole;

import jakarta.validation.constraints.NotBlank;


public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
    @NotBlank(message = "PhoneNumber is required")
    private String phoneNumber;
    private UserRole role;
    
    
    public RegisterRequest(@NotBlank(message = "Name is required") String name,
			@NotBlank(message = "Email is required") String email,
			@NotBlank(message = "Password is required") String password,
			@NotBlank(message = "PhoneNumber is required") String phoneNumber, UserRole role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.role = role;
	}
    public RegisterRequest() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public UserRole getRole() {
		return role;
	}
	public void setRole(UserRole role) {
		this.role = role;
	}
	

}
