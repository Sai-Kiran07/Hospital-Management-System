package com.sai.learningproject.controller;

import com.sai.learningproject.dto.MedicineDTO;
import com.sai.learningproject.service.MedicineService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
@Tag(name = "Medicine Inventory", description = "APIs for managing medicine inventory, stock levels, and expiry tracking")
public class MedicineController {
    
    private final MedicineService medicineService;
    
    @PostMapping
    public ResponseEntity<MedicineDTO> createMedicine(@Valid @RequestBody MedicineDTO medicineDTO) {
        MedicineDTO createdMedicine = medicineService.createMedicine(medicineDTO);
        return new ResponseEntity<>(createdMedicine, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicineDTO> getMedicineById(@PathVariable Long id) {
        MedicineDTO medicine = medicineService.getMedicineById(id);
        return ResponseEntity.ok(medicine);
    }
    
    @GetMapping
    public ResponseEntity<List<MedicineDTO>> getAllMedicines() {
        List<MedicineDTO> medicines = medicineService.getAllMedicines();
        return ResponseEntity.ok(medicines);
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<MedicineDTO>> getMedicinesByCategory(@PathVariable String category) {
        List<MedicineDTO> medicines = medicineService.getMedicinesByCategory(category);
        return ResponseEntity.ok(medicines);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<MedicineDTO>> searchMedicines(@RequestParam String name) {
        List<MedicineDTO> medicines = medicineService.searchMedicinesByName(name);
        return ResponseEntity.ok(medicines);
    }
    
    @GetMapping("/low-stock")
    public ResponseEntity<List<MedicineDTO>> getLowStockMedicines() {
        List<MedicineDTO> medicines = medicineService.getLowStockMedicines();
        return ResponseEntity.ok(medicines);
    }
    
    @GetMapping("/expired")
    public ResponseEntity<List<MedicineDTO>> getExpiredMedicines() {
        List<MedicineDTO> medicines = medicineService.getExpiredMedicines();
        return ResponseEntity.ok(medicines);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MedicineDTO> updateMedicine(
            @PathVariable Long id, 
            @Valid @RequestBody MedicineDTO medicineDTO) {
        MedicineDTO updatedMedicine = medicineService.updateMedicine(id, medicineDTO);
        return ResponseEntity.ok(updatedMedicine);
    }
    
    @PutMapping("/{id}/stock")
    public ResponseEntity<MedicineDTO> updateStock(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> stockUpdate) {
        Integer quantity = stockUpdate.get("quantity");
        MedicineDTO updatedMedicine = medicineService.updateStock(id, quantity);
        return ResponseEntity.ok(updatedMedicine);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}
