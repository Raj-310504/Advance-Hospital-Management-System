package com.example.HMS.mapper;

import com.example.HMS.dto.AdminResponseDTO;
import com.example.HMS.entity.Admin;

public class AdminMapper {

    public static AdminResponseDTO toResponse(Admin admin) {
        AdminResponseDTO dto = new AdminResponseDTO();
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setEmail(admin.getEmail());
        dto.setRole(admin.getRole());
        return dto;
    }
}
