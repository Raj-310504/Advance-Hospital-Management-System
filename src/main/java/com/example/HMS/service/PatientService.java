package com.example.HMS.service;

import com.example.HMS.dto.PatientRequestDTO;
import com.example.HMS.dto.PatientResponseDTO;
import com.example.HMS.entity.Insurance;
import com.example.HMS.entity.Patient;
import com.example.HMS.mapper.PatientMapper;
import com.example.HMS.repository.InsuranceRepository;
import com.example.HMS.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private InsuranceRepository insuranceRepository;

    public PatientResponseDTO createPatient(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());
        patient.setGender(dto.getGender());
        patient.setBirthDate(dto.getBirthDate());
        patient.setBloodGroup(dto.getBloodGroup());

        if(dto.getInsuranceId() != null){
            Insurance insurance = insuranceRepository.findById(dto.getInsuranceId())
                    .orElseThrow(()-> new RuntimeException("Insurance not found"));
            patient.setInsurance(insurance);
        }
        return PatientMapper.toResponse(patientRepository.save(patient));
    }

    public PatientResponseDTO getPatientById(Long id) {
        return PatientMapper.toResponse(
                patientRepository.findById(id).orElseThrow(()-> new RuntimeException("Patient not found"))
        );
    }

    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(PatientMapper::toResponse)
                .toList();
    }

    public PatientResponseDTO updatePatient(@Valid Long id, @Valid PatientRequestDTO dto) {
        Patient patient =  patientRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Patient not found"));
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());
        patient.setGender(dto.getGender());
        patient.setBirthDate(dto.getBirthDate());
        patient.setBloodGroup(dto.getBloodGroup());

        if(dto.getInsuranceId() != null){
            Insurance insurance = insuranceRepository.findById(dto.getInsuranceId())
                    .orElseThrow(()-> new RuntimeException("Insurance not found"));

            patient.setInsurance(insurance);
            insurance.setPatient(patient);
        }
        return PatientMapper.toResponse(patientRepository.save(patient));
    }

    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("Patient not found"));

        patientRepository.delete(patient);
    }

    @Transactional
    public void disassociateInsuranceFromPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        patient.setInsurance(null);
    }
}
