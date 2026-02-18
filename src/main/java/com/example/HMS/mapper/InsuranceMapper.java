package com.example.HMS.mapper;

import com.example.HMS.dto.InsuranceResponseDTO;
import com.example.HMS.entity.Insurance;

public class InsuranceMapper {
    public static InsuranceResponseDTO toResponse(Insurance insurance) {
        InsuranceResponseDTO dto = new InsuranceResponseDTO();
        dto.setId(insurance.getId());
        dto.setProvider(insurance.getProvider());
        dto.setPolicyNumber(insurance.getPolicyNumber());
        dto.setValidUntil(insurance.getValidUntil());
        dto.setCreatedAt(insurance.getCreatedAt());

        return dto;
    }
}
