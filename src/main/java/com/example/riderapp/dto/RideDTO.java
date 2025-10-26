package com.example.riderapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideDTO
{
    private Long id;
    private Long riderId;
    private String riderName;
    private Long driverId;
    private String driverName;
    private String pickupLocation;
    private String dropoffLocation;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal distance;
    private Integer duration;
    private BigDecimal totalFare;
    private String status;
    private LocalDateTime createdAt;
}