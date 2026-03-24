package com.sai.learningproject.service;

import com.sai.learningproject.dto.BillDTO;
import com.sai.learningproject.entity.Bill;
import com.sai.learningproject.entity.Patient;
import com.sai.learningproject.entity.Appointment;
import com.sai.learningproject.enums.PaymentStatus;
import com.sai.learningproject.exception.ResourceNotFoundException;
import com.sai.learningproject.repository.BillRepository;
import com.sai.learningproject.repository.PatientRepository;
import com.sai.learningproject.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BillService {
    
    private final BillRepository billRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    
    @Transactional
    public BillDTO createBill(BillDTO billDTO) {
        Patient patient = patientRepository.findById(billDTO.getPatientId())
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + billDTO.getPatientId()));
        
        Bill bill = new Bill();
        bill.setPatient(patient);
        
        if (billDTO.getAppointmentId() != null) {
            Appointment appointment = appointmentRepository.findById(billDTO.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + billDTO.getAppointmentId()));
            bill.setAppointment(appointment);
            
            // Auto-set consultation fee from doctor if not provided
            if (billDTO.getConsultationFee() == null && appointment.getDoctor().getConsultationFee() != null) {
                bill.setConsultationFee(appointment.getDoctor().getConsultationFee());
            } else {
                bill.setConsultationFee(billDTO.getConsultationFee());
            }
        } else {
            bill.setConsultationFee(billDTO.getConsultationFee());
        }
        
        bill.setMedicineCost(billDTO.getMedicineCost());
        bill.setLabTestCost(billDTO.getLabTestCost());
        bill.setRoomCharges(billDTO.getRoomCharges());
        bill.setOtherCharges(billDTO.getOtherCharges());
        bill.setPaymentStatus(PaymentStatus.PENDING);
        bill.setPaymentMethod(billDTO.getPaymentMethod());
        
        Bill savedBill = billRepository.save(bill);
        return convertToDTO(savedBill);
    }
    
    public BillDTO getBillById(Long id) {
        Bill bill = billRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
        return convertToDTO(bill);
    }
    
    public List<BillDTO> getAllBills() {
        return billRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<BillDTO> getBillsByPatient(Long patientId) {
        return billRepository.findByPatientId(patientId).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<BillDTO> getBillsByPaymentStatus(PaymentStatus status) {
        return billRepository.findByPaymentStatus(status).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public Double getTotalRevenue() {
        Double revenue = billRepository.getTotalRevenue();
        return revenue != null ? revenue : 0.0;
    }
    
    public Double getTotalPendingAmount() {
        Double pending = billRepository.getTotalPendingAmount();
        return pending != null ? pending : 0.0;
    }
    
    @Transactional
    public BillDTO updateBill(Long id, BillDTO billDTO) {
        Bill bill = billRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
        
        bill.setConsultationFee(billDTO.getConsultationFee());
        bill.setMedicineCost(billDTO.getMedicineCost());
        bill.setLabTestCost(billDTO.getLabTestCost());
        bill.setRoomCharges(billDTO.getRoomCharges());
        bill.setOtherCharges(billDTO.getOtherCharges());
        bill.setPaymentMethod(billDTO.getPaymentMethod());
        
        if (billDTO.getPaymentStatus() != null) {
            bill.setPaymentStatus(billDTO.getPaymentStatus());
        }
        
        Bill updatedBill = billRepository.save(bill);
        return convertToDTO(updatedBill);
    }
    
    @Transactional
    public BillDTO markAsPaid(Long id, String paymentMethod) {
        Bill bill = billRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
        
        bill.setPaymentStatus(PaymentStatus.PAID);
        bill.setPaymentMethod(paymentMethod);
        
        Bill updatedBill = billRepository.save(bill);
        return convertToDTO(updatedBill);
    }
    
    @Transactional
    public void deleteBill(Long id) {
        if (!billRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bill not found with id: " + id);
        }
        billRepository.deleteById(id);
    }
    
    private BillDTO convertToDTO(Bill bill) {
        BillDTO dto = new BillDTO();
        dto.setId(bill.getId());
        dto.setPatientId(bill.getPatient().getId());
        dto.setPatientName(bill.getPatient().getName());
        
        if (bill.getAppointment() != null) {
            dto.setAppointmentId(bill.getAppointment().getId());
        }
        
        dto.setConsultationFee(bill.getConsultationFee());
        dto.setMedicineCost(bill.getMedicineCost());
        dto.setLabTestCost(bill.getLabTestCost());
        dto.setRoomCharges(bill.getRoomCharges());
        dto.setOtherCharges(bill.getOtherCharges());
        dto.setTotalAmount(bill.getTotalAmount());
        dto.setPaymentStatus(bill.getPaymentStatus());
        dto.setPaymentMethod(bill.getPaymentMethod());
        dto.setBillDate(bill.getBillDate());
        
        return dto;
    }
}
