package com.example.riderapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverDTO {
    private Long id;
    private Long userId;
    private String driverName;
    private String driverEmail;
    private String driverPhone;
    private String licenseNumber;
    private Integer yearsOfExperience;
    private Boolean isAvailable;
    private BigDecimal currentLatitude;
    private BigDecimal currentLongitude;
    private Integer totalRides;
    private BigDecimal rating;
    private LocalDateTime createdAt;
}

