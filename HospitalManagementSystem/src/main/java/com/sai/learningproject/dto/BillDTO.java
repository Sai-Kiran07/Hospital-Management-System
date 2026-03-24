package com.sai.learningproject.dto;

import com.sai.learningproject.enums.PaymentStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillDTO {
    
    private Long id;
    
    @NotNull(message = "Patient ID is required")
    private Long patientId;
    
    private String patientName;
    
    private Long appointmentId;
    
    @Min(value = 0, message = "Consultation fee cannot be negative")
    private Double consultationFee;
    
    @Min(value = 0, message = "Medicine cost cannot be negative")
    private Double medicineCost;
    
    @Min(value = 0, message = "Lab test cost cannot be negative")
    private Double labTestCost;
    
    @Min(value = 0, message = "Room charges cannot be negative")
    private Double roomCharges;
    
    @Min(value = 0, message = "Other charges cannot be negative")
    private Double otherCharges;
    
    private Double totalAmount;
    
    private PaymentStatus paymentStatus;
    
    private String paymentMethod;
    
    private LocalDateTime billDate;
}
