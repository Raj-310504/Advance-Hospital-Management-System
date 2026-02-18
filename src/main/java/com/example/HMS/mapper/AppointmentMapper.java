package com.example.HMS.mapper;

import com.example.HMS.dto.AppointmentResponseDTO;
import com.example.HMS.entity.Appointment;

public class AppointmentMapper {

    public static AppointmentResponseDTO toResponse(Appointment appointment) {
        AppointmentResponseDTO dto = new AppointmentResponseDTO();
        dto.setId(appointment.getId());
        dto.setAppointmentTime(appointment.getAppointmentTime());
        dto.setReason(appointment.getReason());
        dto.setStatus(appointment.getStatus());

        dto.setPatient(
                PatientMapper.toSimple(appointment.getPatient())
        );

        dto.setDoctor(
                DoctorMapper.toSimple(appointment.getDoctor())
        );

        return dto;
    }
}
