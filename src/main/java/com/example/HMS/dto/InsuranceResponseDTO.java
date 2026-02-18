package com.example.HMS.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class  InsuranceResponseDTO {
    private Long id;
    private String provider;
    private String policyNumber;
    private LocalDate validUntil;
    private LocalDateTime createdAt;
}
