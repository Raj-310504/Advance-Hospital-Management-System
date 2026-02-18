package com.example.HMS.controller;

import com.example.HMS.dto.DoctorRequestDTO;
import com.example.HMS.dto.DoctorResponseDTO;
import com.example.HMS.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<DoctorResponseDTO> createDoctor(
            @RequestBody DoctorRequestDTO dto) {
        return ResponseEntity.ok(doctorService.createDoctor(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> getDoctor(
            @PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/by-department/{departmentId}")
    public ResponseEntity<List<DoctorResponseDTO>> getDoctorsByDepartment(
            @PathVariable Long departmentId ) {
        return ResponseEntity.ok(doctorService.getDoctorsByDepartment(departmentId));
    }
}
