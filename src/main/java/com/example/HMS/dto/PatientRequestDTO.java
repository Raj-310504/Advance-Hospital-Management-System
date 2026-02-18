package com.example.HMS.dto;

import com.example.HMS.entity.type.BloodGroupType;
import com.example.HMS.entity.type.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PatientRequestDTO {
    private String name;
    private String email;
    private Gender gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;

    // optional
    private Long insuranceId;
}
