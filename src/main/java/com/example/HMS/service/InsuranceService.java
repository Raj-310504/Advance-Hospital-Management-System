package com.example.HMS.service;

import com.example.HMS.dto.InsuranceRequestDTO;
import com.example.HMS.dto.InsuranceResponseDTO;
import com.example.HMS.entity.Insurance;
import com.example.HMS.entity.Patient;
import com.example.HMS.mapper.InsuranceMapper;
import com.example.HMS.repository.InsuranceRepository;
import com.example.HMS.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private PatientRepository patientRepository;


    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id: " + patientId));

        patient.setInsurance(insurance);

        insurance.setPatient(patient);// bidirectional consistency maintenance

        return patient;
    }

    public InsuranceResponseDTO createInsurance(InsuranceRequestDTO dto) {
        Insurance insurance = new Insurance();
        insurance.setProvider(dto.getProvider());
        insurance.setPolicyNumber(dto.getPolicyNumber());
        insurance.setValidUntil(dto.getValidUntil());

        return InsuranceMapper.toResponse(
                insuranceRepository.save(insurance));
    }


    public InsuranceResponseDTO getInsuranceById(Long id) {
        return InsuranceMapper.toResponse(
                insuranceRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Insurance with id: " + id)));
    }

}
