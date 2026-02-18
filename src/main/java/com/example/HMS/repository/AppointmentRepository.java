package com.example.HMS.repository;

import com.example.HMS.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    @Modifying
    @Query(value = "update appointment set status = 'PENDING' where status is null", nativeQuery = true)
    int backfillNullStatusToPending();
}
