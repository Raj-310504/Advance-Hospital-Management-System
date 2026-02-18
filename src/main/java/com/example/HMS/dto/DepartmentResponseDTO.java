package com.example.HMS.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DepartmentResponseDTO {
    private Long id;
    private String name;

    private DoctorSimpleDTO headDoctor;
    private List<DoctorSimpleDTO> doctors;
}
