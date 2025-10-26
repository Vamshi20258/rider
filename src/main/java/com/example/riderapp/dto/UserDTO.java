package com.example.riderapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class UserDTO
    {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private String userType;
        private BigDecimal rating;
        private Boolean isActive;
        private LocalDateTime createdAt;
    }
