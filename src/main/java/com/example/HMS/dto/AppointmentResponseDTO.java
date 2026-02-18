package com.example.HMS.dto;

import com.example.HMS.entity.type.AppointmentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentResponseDTO {
    private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private AppointmentStatus status;

    private PatientSimpleDTO patient;
    private DoctorSimpleDTO doctor;
}
