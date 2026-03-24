package com.sai.learningproject.service;

import com.sai.learningproject.dto.MedicineDTO;
import com.sai.learningproject.entity.Medicine;
import com.sai.learningproject.exception.ResourceNotFoundException;
import com.sai.learningproject.exception.DuplicateResourceException;
import com.sai.learningproject.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicineService {
    
    private final MedicineRepository medicineRepository;
    
    @Transactional
    public MedicineDTO createMedicine(MedicineDTO medicineDTO) {
        if (medicineRepository.existsByName(medicineDTO.getName())) {
            throw new DuplicateResourceException("Medicine with name " + medicineDTO.getName() + " already exists");
        }
        
        Medicine medicine = convertToEntity(medicineDTO);
        Medicine savedMedicine = medicineRepository.save(medicine);
        return convertToDTO(savedMedicine);
    }
    
    public MedicineDTO getMedicineById(Long id) {
        Medicine medicine = medicineRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id: " + id));
        return convertToDTO(medicine);
    }
    
    public List<MedicineDTO> getAllMedicines() {
        return medicineRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MedicineDTO> getMedicinesByCategory(String category) {
        return medicineRepository.findByCategory(category).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MedicineDTO> searchMedicinesByName(String name) {
        return medicineRepository.findByNameContainingIgnoreCase(name).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MedicineDTO> getLowStockMedicines() {
        return medicineRepository.findLowStockMedicines().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MedicineDTO> getExpiredMedicines() {
        return medicineRepository.findExpiredMedicines().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public MedicineDTO updateMedicine(Long id, MedicineDTO medicineDTO) {
        Medicine medicine = medicineRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id: " + id));
        
        if (!medicineDTO.getName().equals(medicine.getName())) {
            if (medicineRepository.existsByName(medicineDTO.getName())) {
                throw new DuplicateResourceException("Medicine with name " + medicineDTO.getName() + " already exists");
            }
        }
        
        updateEntityFromDTO(medicine, medicineDTO);
        Medicine updatedMedicine = medicineRepository.save(medicine);
        return convertToDTO(updatedMedicine);
    }
    
    @Transactional
    public MedicineDTO updateStock(Long id, Integer quantity) {
        Medicine medicine = medicineRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id: " + id));
        
        int newStock = medicine.getStockQuantity() + quantity;
        if (newStock < 0) {
            throw new IllegalStateException("Insufficient stock. Available: " + medicine.getStockQuantity());
        }
        
        medicine.setStockQuantity(newStock);
        Medicine updatedMedicine = medicineRepository.save(medicine);
        return convertToDTO(updatedMedicine);
    }
    
    @Transactional
    public void deleteMedicine(Long id) {
        if (!medicineRepository.existsById(id)) {
            throw new ResourceNotFoundException("Medicine not found with id: " + id);
        }
        medicineRepository.deleteById(id);
    }
    
    private MedicineDTO convertToDTO(Medicine medicine) {
        MedicineDTO dto = new MedicineDTO();
        dto.setId(medicine.getId());
        dto.setName(medicine.getName());
        dto.setDescription(medicine.getDescription());
        dto.setManufacturer(medicine.getManufacturer());
        dto.setPrice(medicine.getPrice());
        dto.setStockQuantity(medicine.getStockQuantity());
        dto.setCategory(medicine.getCategory());
        dto.setExpiryDate(medicine.getExpiryDate());
        return dto;
    }
    
    private Medicine convertToEntity(MedicineDTO dto) {
        Medicine medicine = new Medicine();
        medicine.setName(dto.getName());
        medicine.setDescription(dto.getDescription());
        medicine.setManufacturer(dto.getManufacturer());
        medicine.setPrice(dto.getPrice());
        medicine.setStockQuantity(dto.getStockQuantity());
        medicine.setCategory(dto.getCategory());
        medicine.setExpiryDate(dto.getExpiryDate());
        return medicine;
    }
    
    private void updateEntityFromDTO(Medicine medicine, MedicineDTO dto) {
        medicine.setName(dto.getName());
        medicine.setDescription(dto.getDescription());
        medicine.setManufacturer(dto.getManufacturer());
        medicine.setPrice(dto.getPrice());
        medicine.setStockQuantity(dto.getStockQuantity());
        medicine.setCategory(dto.getCategory());
        medicine.setExpiryDate(dto.getExpiryDate());
    }
}
