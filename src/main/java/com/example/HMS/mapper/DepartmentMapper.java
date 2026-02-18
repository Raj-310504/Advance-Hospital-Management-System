package com.example.HMS.mapper;

import com.example.HMS.dto.DepartmentResponseDTO;
import com.example.HMS.dto.DepartmentSimpleDTO;
import com.example.HMS.entity.Department;

import java.util.stream.Collectors;

public class DepartmentMapper {
    public static DepartmentResponseDTO toResponse(Department department) {

        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());

        if (department.getHeadDoctor() != null) {
            dto.setHeadDoctor(
                    DoctorMapper.toSimple(department.getHeadDoctor()));
        }

        if (department.getDoctors() != null) {
            dto.setDoctors(
                    department.getDoctors().stream()
                            .map(DoctorMapper::toSimple)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    public static DepartmentSimpleDTO toSimple(Department department) {
        DepartmentSimpleDTO dto = new DepartmentSimpleDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        return dto;
    }
}
