package com.example.HMS.controller;

import com.example.HMS.dto.InsuranceRequestDTO;
import com.example.HMS.dto.InsuranceResponseDTO;
import com.example.HMS.service.InsuranceService;
import com.example.HMS.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/insurances")
public class InsuranceController {

    @Autowired
    private InsuranceService insuranceService;

    @PostMapping
    public ResponseEntity<InsuranceResponseDTO> createInsurance(
            @RequestBody InsuranceRequestDTO dto
    ) {
        return ResponseEntity.ok(insuranceService.createInsurance(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceResponseDTO> getInsurance(
            @PathVariable Long id) {
        return ResponseEntity.ok(insuranceService.getInsuranceById(id));
    }

}
