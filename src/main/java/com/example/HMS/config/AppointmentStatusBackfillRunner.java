package com.example.HMS.config;

import com.example.HMS.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class AppointmentStatusBackfillRunner implements CommandLineRunner {

    private final AppointmentRepository appointmentRepository;

    @Override
    @Transactional
    public void run(String... args) {
        appointmentRepository.backfillNullStatusToPending();
    }
}
