package com.sai.learningproject.dto;

import com.sai.learningproject.enums.AppointmentStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {
    
    private Long id;
    
    @NotNull(message = "Patient ID is required")
    private Long patientId;
    
    private String patientName;
    
    @NotNull(message = "Doctor ID is required")
    private Long doctorId;
    
    private String doctorName;
    
    @NotNull(message = "Appointment date is required")
    @Future(message = "Appointment date must be in future")
    private LocalDateTime appointmentDate;
    
    private AppointmentStatus status;
    
    private String symptoms;
    
    private String diagnosis;
    
    private String prescription;
    
    private String notes;
}
