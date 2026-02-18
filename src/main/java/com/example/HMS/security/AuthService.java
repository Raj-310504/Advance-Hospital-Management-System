package com.example.HMS.security;

import com.example.HMS.dto.LoginRequestDTO;
import com.example.HMS.dto.LoginResponseDTO;
import com.example.HMS.dto.SignupResponseDTO;
import com.example.HMS.entity.User;
import com.example.HMS.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;// check username+password
    private final AuthUtil authUtil;// generate jwt
    private final UserRepository userRepository;// call db
    private final PasswordEncoder passwordEncoder;
    private static final Set<String> ALLOWED_SIGNUP_ROLES = Set.of("PATIENT", "DOCTOR");

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDTO.getUsername(),
                        loginRequestDTO.getPassword())
        );

        User user  = (User) authentication.getPrincipal(); //principal = logged in user

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDTO(token,user.getId());
    }

    public SignupResponseDTO signup(LoginRequestDTO signupRequestDTO) {
        User user = userRepository.findByUsername(signupRequestDTO.getUsername()).orElse(null);

        if(user != null) throw new RuntimeException("User already exists");

        String requestedRole = signupRequestDTO.getRole();
        String roleToSave = (requestedRole == null || requestedRole.isBlank())
                ? "PATIENT"
                : requestedRole.trim().toUpperCase();

        if (!ALLOWED_SIGNUP_ROLES.contains(roleToSave)) {
            throw new IllegalArgumentException("Invalid role for signup. Allowed roles: PATIENT, DOCTOR");
        }

        user = userRepository.save(User.builder()
                .username(signupRequestDTO.getUsername())
                .password(passwordEncoder.encode(signupRequestDTO.getPassword()))
                .role(roleToSave)
                .build());

        return new  SignupResponseDTO(
                user.getId(),user.getUsername()
        );
    }
}
