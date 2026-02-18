package com.example.HMS.controller;

import com.example.HMS.dto.DepartmentRequestDTO;
import com.example.HMS.dto.DepartmentResponseDTO;
import com.example.HMS.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> createDepartment(
            @RequestBody DepartmentRequestDTO dto) {
        return ResponseEntity.ok(departmentService.createDepartment(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartment(
            @PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    // many-to-many mapping
    @PutMapping("/{departmentId}/doctors/{doctorId}")
    public ResponseEntity<Void> assignDoctorToDepartment(
            @PathVariable Long departmentId,
            @PathVariable Long doctorId) {
        departmentService.assignDoctor(departmentId,doctorId);
        return ResponseEntity.ok().build();
    }
}
