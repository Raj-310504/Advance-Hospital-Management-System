package com.example.HMS.dto;

import com.example.HMS.entity.type.AppointmentStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppointmentStatusUpdateRequestDTO {
    private AppointmentStatus status;
}
