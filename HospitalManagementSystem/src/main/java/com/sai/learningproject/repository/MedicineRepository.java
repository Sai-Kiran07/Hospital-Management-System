package com.sai.learningproject.repository;

import com.sai.learningproject.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    
    Optional<Medicine> findByName(String name);
    
    List<Medicine> findByCategory(String category);
    
    List<Medicine> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT m FROM Medicine m WHERE m.stockQuantity < 10")
    List<Medicine> findLowStockMedicines();
    
    @Query("SELECT m FROM Medicine m WHERE m.expiryDate < CURRENT_TIMESTAMP")
    List<Medicine> findExpiredMedicines();
    
    boolean existsByName(String name);
}
