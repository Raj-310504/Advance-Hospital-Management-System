package com.example.HMS.service;

import com.example.HMS.dto.AdminRequestDTO;
import com.example.HMS.dto.AdminResponseDTO;
import com.example.HMS.entity.Admin;
import com.example.HMS.mapper.AdminMapper;
import com.example.HMS.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public AdminResponseDTO createAdmin(AdminRequestDTO dto) {
        Admin admin = new Admin();
        admin.setName(dto.getName());
        admin.setEmail(dto.getEmail());
        admin.setRole("ADMIN");

        return AdminMapper.toResponse(adminRepository.save(admin));
    }

    public AdminResponseDTO getAdminById(Long id) {
        return AdminMapper.toResponse(
                adminRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Admin not found"))
        );
    }

    public List<AdminResponseDTO> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(AdminMapper::toResponse)
                .toList();
    }

    public AdminResponseDTO updateAdmin(Long id, AdminRequestDTO dto) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        admin.setName(dto.getName());
        admin.setEmail(dto.getEmail());
        return AdminMapper.toResponse(adminRepository.save(admin));
    }

    public void deleteAdmin(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        adminRepository.delete(admin);
    }
}
