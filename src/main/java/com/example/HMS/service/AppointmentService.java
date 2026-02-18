package com.example.HMS.service;

import com.example.HMS.dto.AppointmentRequestDTO;
import com.example.HMS.dto.AppointmentResponseDTO;
import com.example.HMS.entity.Appointment;
import com.example.HMS.entity.Doctor;
import com.example.HMS.entity.Patient;
import com.example.HMS.entity.type.AppointmentStatus;
import com.example.HMS.exception.AppointmentNotFoundException;
import com.example.HMS.exception.DoctorNotFoundException;
import com.example.HMS.mapper.AppointmentMapper;
import com.example.HMS.repository.AppointmentRepository;
import com.example.HMS.repository.DoctorRepository;
import com.example.HMS.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private AppointmentMapper  appointmentMapper;


    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    public AppointmentResponseDTO bookAppointment(AppointmentRequestDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(()-> new RuntimeException("Patient not found"));
        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(()-> new RuntimeException("Doctor not found"));

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentTime(dto.getAppointmentTime());
        appointment.setReason(dto.getReason());
        appointment.setStatus(AppointmentStatus.PENDING);

        return AppointmentMapper.toResponse(
                appointmentRepository.save(appointment));
    }

    public AppointmentResponseDTO getAppointmentById(Long id) {
        return  AppointmentMapper.toResponse(
                appointmentRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("Appointment not found")));
    }

    public List<AppointmentResponseDTO> getAppointmentByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    public List<AppointmentResponseDTO> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    public void cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    public AppointmentResponseDTO updateAppointmentStatus(Long id, AppointmentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status is required");
        }
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));
        appointment.setStatus(status);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Transactional
    public AppointmentResponseDTO reAssignAppointmentToAnotherDoctor(
            Long appointmentId,
            Long doctorId
    ) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));

        Doctor newDoctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));

        // same doctor check
        if (appointment.getDoctor() != null &&
                appointment.getDoctor().getId().equals(doctorId)) {
            throw new IllegalArgumentException("Appointment already assigned to this doctor");
        }

        // re-assign
        appointment.setDoctor(newDoctor);

        // no save() needed (managed entity + transactional)
        return appointmentMapper.toResponse(appointment);
    }
}
