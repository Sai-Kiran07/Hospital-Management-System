package com.sai.learningproject.controller;

import com.sai.learningproject.dto.BillDTO;
import com.sai.learningproject.enums.PaymentStatus;
import com.sai.learningproject.service.BillService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
@Tag(name = "Billing & Payment", description = "APIs for generating bills, payment tracking, and revenue analytics")
public class BillController {
    
    private final BillService billService;
    
    @PostMapping
    public ResponseEntity<BillDTO> createBill(@Valid @RequestBody BillDTO billDTO) {
        BillDTO createdBill = billService.createBill(billDTO);
        return new ResponseEntity<>(createdBill, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BillDTO> getBillById(@PathVariable Long id) {
        BillDTO bill = billService.getBillById(id);
        return ResponseEntity.ok(bill);
    }
    
    @GetMapping
    public ResponseEntity<List<BillDTO>> getAllBills() {
        List<BillDTO> bills = billService.getAllBills();
        return ResponseEntity.ok(bills);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<BillDTO>> getBillsByPatient(@PathVariable Long patientId) {
        List<BillDTO> bills = billService.getBillsByPatient(patientId);
        return ResponseEntity.ok(bills);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillDTO>> getBillsByPaymentStatus(@PathVariable PaymentStatus status) {
        List<BillDTO> bills = billService.getBillsByPaymentStatus(status);
        return ResponseEntity.ok(bills);
    }
    
    @GetMapping("/revenue/total")
    public ResponseEntity<Map<String, Double>> getTotalRevenue() {
        Double revenue = billService.getTotalRevenue();
        Map<String, Double> response = new HashMap<>();
        response.put("totalRevenue", revenue);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/revenue/pending")
    public ResponseEntity<Map<String, Double>> getTotalPendingAmount() {
        Double pending = billService.getTotalPendingAmount();
        Map<String, Double> response = new HashMap<>();
        response.put("totalPending", pending);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<BillDTO> updateBill(
            @PathVariable Long id, 
            @Valid @RequestBody BillDTO billDTO) {
        BillDTO updatedBill = billService.updateBill(id, billDTO);
        return ResponseEntity.ok(updatedBill);
    }
    
    @PutMapping("/{id}/pay")
    public ResponseEntity<BillDTO> markAsPaid(
            @PathVariable Long id,
            @RequestBody Map<String, String> paymentDetails) {
        String paymentMethod = paymentDetails.get("paymentMethod");
        BillDTO paidBill = billService.markAsPaid(id, paymentMethod);
        return ResponseEntity.ok(paidBill);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }
}
