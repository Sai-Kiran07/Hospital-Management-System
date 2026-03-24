package com.sai.learningproject.repository;

import com.sai.learningproject.entity.Bill;
import com.sai.learningproject.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    
    List<Bill> findByPatientId(Long patientId);
    
    List<Bill> findByPaymentStatus(PaymentStatus status);
    
    List<Bill> findByPatientIdAndPaymentStatus(Long patientId, PaymentStatus status);
    
    @Query("SELECT SUM(b.totalAmount) FROM Bill b WHERE b.paymentStatus = 'PAID'")
    Double getTotalRevenue();
    
    @Query("SELECT SUM(b.totalAmount) FROM Bill b WHERE b.paymentStatus = 'PENDING'")
    Double getTotalPendingAmount();
}
