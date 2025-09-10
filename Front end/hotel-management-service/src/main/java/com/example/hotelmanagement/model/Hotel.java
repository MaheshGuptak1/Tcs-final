package com.example.hotelmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "hotels")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Hotel name is required")
    @Size(max = 100, message = "Hotel name must not exceed 100 characters")
    private String name;

    @NotBlank(message = "Address is required")
    @Size(max = 200, message = "Address must not exceed 200 characters")
    private String address;

    @NotBlank(message = "City is required")
    @Size(max = 50, message = "City must not exceed 50 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(max = 50, message = "State must not exceed 50 characters")
    private String state;

    @NotBlank(message = "Postal code is required")
    @Size(max = 10, message = "Postal code must not exceed 10 characters")
    private String postalCode;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,15}$", message = "Invalid phone number format")
    private String phoneNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotBlank(message = "Check-in time is required")
    private String checkInTime;

    @NotBlank(message = "Check-out time is required")
    private String checkOutTime;

    @NotBlank(message = "Early check-in time is required")
    private String earlyCheckInTime;

    @NotNull(message = "Early check-in amount is required")
    @DecimalMin(value = "0.0", message = "Early check-in amount must be non-negative")
    private Double earlyCheckInAmount;

    @NotNull(message = "Late check-out amount is required")
    @DecimalMin(value = "0.0", message = "Late check-out amount must be non-negative")
    private Double lateCheckOutAmount;

    @NotNull(message = "Late check-out max hours is required")
    @Min(value = 1, message = "Late check-out max hours must be at least 1")
    @Max(value = 24, message = "Late check-out max hours must not exceed 24")
    private Integer lateCheckOutMaxHours;

    @NotNull(message = "Deposit amount is required")
    @DecimalMin(value = "0.0", message = "Deposit amount must be non-negative")
    private Double depositAmount;

    @NotNull(message = "Services available flag is required")
    private Boolean servicesAvailable;

    // Food Service fields
    private Integer foodHowManyTimes;
    private Double foodPrice;
    
    // Laundry Service fields
    private Double laundryPrice;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "ACTIVE|INACTIVE", message = "Status must be ACTIVE or INACTIVE")
    private String status;

    @Column(updatable = false)
    private LocalDateTime createdDate;

    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
    }

    // Constructors
    public Hotel() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCheckInTime() { return checkInTime; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }

    public String getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(String checkOutTime) { this.checkOutTime = checkOutTime; }

    public String getEarlyCheckInTime() { return earlyCheckInTime; }
    public void setEarlyCheckInTime(String earlyCheckInTime) { this.earlyCheckInTime = earlyCheckInTime; }

    public Double getEarlyCheckInAmount() { return earlyCheckInAmount; }
    public void setEarlyCheckInAmount(Double earlyCheckInAmount) { this.earlyCheckInAmount = earlyCheckInAmount; }

    public Double getLateCheckOutAmount() { return lateCheckOutAmount; }
    public void setLateCheckOutAmount(Double lateCheckOutAmount) { this.lateCheckOutAmount = lateCheckOutAmount; }

    public Integer getLateCheckOutMaxHours() { return lateCheckOutMaxHours; }
    public void setLateCheckOutMaxHours(Integer lateCheckOutMaxHours) { this.lateCheckOutMaxHours = lateCheckOutMaxHours; }

    public Double getDepositAmount() { return depositAmount; }
    public void setDepositAmount(Double depositAmount) { this.depositAmount = depositAmount; }

    public Boolean getServicesAvailable() { return servicesAvailable; }
    public void setServicesAvailable(Boolean servicesAvailable) { this.servicesAvailable = servicesAvailable; }

    public Integer getFoodHowManyTimes() { return foodHowManyTimes; }
    public void setFoodHowManyTimes(Integer foodHowManyTimes) { this.foodHowManyTimes = foodHowManyTimes; }
    
    public Double getFoodPrice() { return foodPrice; }
    public void setFoodPrice(Double foodPrice) { this.foodPrice = foodPrice; }
    
    public Double getLaundryPrice() { return laundryPrice; }
    public void setLaundryPrice(Double laundryPrice) { this.laundryPrice = laundryPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
