package com.example.HMS.controller;

import com.example.HMS.dto.AppointmentRequestDTO;
import com.example.HMS.dto.AppointmentResponseDTO;
import com.example.HMS.dto.AppointmentStatusUpdateRequestDTO;
import com.example.HMS.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> bookAppointment(
            @RequestBody AppointmentRequestDTO dto
    ) {
        return ResponseEntity.ok(appointmentService.bookAppointment(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDTO> getAppointmentById(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getAppointmentByPatient(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentResponseDTO>> getByDoctor(
            @PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByDoctor(doctorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{appointmentId}/reassign/{doctorId}")
    public ResponseEntity<AppointmentResponseDTO> reAssignDoctor(
            @PathVariable Long appointmentId,
            @PathVariable Long doctorId
    ) {
        return ResponseEntity.ok(appointmentService.reAssignAppointmentToAnotherDoctor(appointmentId, doctorId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<AppointmentResponseDTO> updateAppointmentStatus(
            @PathVariable Long id,
            @RequestBody AppointmentStatusUpdateRequestDTO dto
    ) {
        return ResponseEntity.ok(appointmentService.updateAppointmentStatus(id, dto.getStatus()));
    }

}
