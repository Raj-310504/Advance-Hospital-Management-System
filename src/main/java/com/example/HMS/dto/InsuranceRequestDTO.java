package com.example.HMS.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class InsuranceRequestDTO {
    private String provider;
    private String policyNumber;
    private LocalDate validUntil;
}
