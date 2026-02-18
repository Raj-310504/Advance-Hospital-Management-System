package com.example.HMS.service;

import com.example.HMS.dto.DepartmentRequestDTO;
import com.example.HMS.dto.DepartmentResponseDTO;
import com.example.HMS.entity.Department;
import com.example.HMS.entity.Doctor;
import com.example.HMS.mapper.DepartmentMapper;
import com.example.HMS.repository.DepartmentRepository;
import com.example.HMS.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());

        if(dto.getHeadDoctorId() != null){
            Doctor head = doctorRepository.findById(dto.getHeadDoctorId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));
            department.setHeadDoctor(head);

            department.getDoctors().add(head);
        }
        return DepartmentMapper.toResponse(
                departmentRepository.save(department));
    }

    public DepartmentResponseDTO getDepartmentById(Long id) {
        return DepartmentMapper.toResponse(departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found")));
    }

    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::toResponse)
                .toList();
    }

    @Transactional
    public void assignDoctor(Long departmentId, Long doctorId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        if(department.getDoctors().contains(doctor)){
            throw new RuntimeException("Doctor already assigned to this department");
        }

        department.getDoctors().add(doctor);
        doctor.getDepartments().add(department);

        departmentRepository.save(department);

    }
}
