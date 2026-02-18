package com.example.HMS.dto;

import com.example.HMS.entity.type.BloodGroupType;
import com.example.HMS.entity.type.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class PatientResponseDTO {
    private Long id;
    private String name;
    private String email;
    private Gender gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;

    private InsuranceResponseDTO insurance;

    private LocalDateTime createdAt;
}
