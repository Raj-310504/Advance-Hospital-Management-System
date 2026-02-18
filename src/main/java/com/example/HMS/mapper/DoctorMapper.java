package com.example.HMS.mapper;

import com.example.HMS.dto.DoctorResponseDTO;
import com.example.HMS.dto.DoctorSimpleDTO;
import com.example.HMS.entity.Doctor;

import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DoctorMapper {

    public static DoctorResponseDTO toResponse(Doctor doctor) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.setId(doctor.getId());
        dto.setName(doctor.getName());
        dto.setEmail(doctor.getEmail());
        dto.setSpecialization(doctor.getSpecialization());

        if(doctor.getDepartments() != null) {
            dto.setDepartments(
                    doctor.getDepartments().stream()
                            .map(DepartmentMapper::toSimple)
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }

    public static DoctorSimpleDTO toSimple(Doctor doctor) {
        DoctorSimpleDTO dto = new DoctorSimpleDTO();
        dto.setId(doctor.getId());
        dto.setName(doctor.getName());
        dto.setSpecialization(doctor.getSpecialization());
        return dto;
    }

}
