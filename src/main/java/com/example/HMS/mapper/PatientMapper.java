package com.example.HMS.mapper;

import com.example.HMS.dto.PatientResponseDTO;
import com.example.HMS.dto.PatientSimpleDTO;
import com.example.HMS.entity.Patient;

public class PatientMapper {

    public static PatientResponseDTO toResponse(Patient patient) {

        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setEmail(patient.getEmail());
        dto.setGender(patient.getGender());
        dto.setBirthDate(patient.getBirthDate());
        dto.setBloodGroup(patient.getBloodGroup());
        dto.setCreatedAt(patient.getCreatedAt());

        if(patient.getInsurance() != null){
            dto.setInsurance(
                    InsuranceMapper.toResponse(patient.getInsurance())
            );
        }
        return dto;
    }

    public static PatientSimpleDTO toSimple(Patient patient) {
        PatientSimpleDTO dto = new PatientSimpleDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        return dto;
    }

}
