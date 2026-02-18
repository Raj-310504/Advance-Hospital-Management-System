package com.example.HMS.controller;

import com.example.HMS.dto.PatientRequestDTO;
import com.example.HMS.dto.PatientResponseDTO;
import com.example.HMS.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(
            @Valid  @RequestBody PatientRequestDTO dto) {
        return ResponseEntity.ok(patientService.createPatient(dto));
    }

    // get patient by id
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable Long id,
            @RequestBody PatientRequestDTO dto){
        return ResponseEntity.ok(patientService.updatePatient(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        Map<String,String> response = new HashMap<>();
        response.put("message","Patient deleted successfully");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/insurance")
    public ResponseEntity<Map<String, String>> disassociateInsurance(
            @PathVariable Long id) {
        patientService.disassociateInsuranceFromPatient(id);

        return ResponseEntity.ok(
                Map.of("message","Insurance disassociated successfully")
        );
    }
}
