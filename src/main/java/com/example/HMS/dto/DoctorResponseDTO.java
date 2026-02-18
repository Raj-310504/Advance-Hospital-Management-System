package com.example.HMS.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DoctorResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String specialization;

    private List<DepartmentSimpleDTO> departments;
}
