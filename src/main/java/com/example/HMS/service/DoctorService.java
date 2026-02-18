package com.example.HMS.service;

import com.example.HMS.dto.DoctorRequestDTO;
import com.example.HMS.dto.DoctorResponseDTO;
import com.example.HMS.entity.Doctor;
import com.example.HMS.mapper.DoctorMapper;
import com.example.HMS.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public DoctorResponseDTO createDoctor(DoctorRequestDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setEmail(dto.getEmail());
        doctor.setSpecialization(dto.getSpecialization());

        return DoctorMapper.toResponse(doctorRepository.save(doctor));
    }

    public DoctorResponseDTO getDoctorById(Long id) {
        return DoctorMapper.toResponse(doctorRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Doctor Not Found"))
        );
    }

    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }

    public List<DoctorResponseDTO> getDoctorsByDepartment(Long departmentId) {
        return doctorRepository.findByDepartmentsId(departmentId)
                .stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }
}
