package com.sai.learningproject.entity;

import com.sai.learningproject.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "bills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bill {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;
    
    @Column(name = "consultation_fee")
    private Double consultationFee;
    
    @Column(name = "medicine_cost")
    private Double medicineCost;
    
    @Column(name = "lab_test_cost")
    private Double labTestCost;
    
    @Column(name = "room_charges")
    private Double roomCharges;
    
    @Column(name = "other_charges")
    private Double otherCharges;
    
    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;
    
    @Column(name = "payment_method")
    private String paymentMethod; // Cash, Card, UPI, etc.
    
    @Column(name = "bill_date", nullable = false)
    private LocalDateTime billDate;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        billDate = LocalDateTime.now();
        if (paymentStatus == null) {
            paymentStatus = PaymentStatus.PENDING;
        }
        calculateTotal();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        calculateTotal();
    }
    
    private void calculateTotal() {
        totalAmount = (consultationFee != null ? consultationFee : 0.0) +
                     (medicineCost != null ? medicineCost : 0.0) +
                     (labTestCost != null ? labTestCost : 0.0) +
                     (roomCharges != null ? roomCharges : 0.0) +
                     (otherCharges != null ? otherCharges : 0.0);
    }
}
