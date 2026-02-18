package com.example.HMS.repository;

import com.example.HMS.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findByDepartmentsId(Long departmentId);
}