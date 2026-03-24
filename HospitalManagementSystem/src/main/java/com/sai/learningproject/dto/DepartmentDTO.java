package com.sai.learningproject.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {
    
    private Long id;
    
    @NotBlank(message = "Department name is required")
    private String name;
    
    private String description;
    
    private String headOfDepartment;
    
    @Min(value = 0, message = "Total beds must be positive")
    private Integer totalBeds;
    
    @Min(value = 0, message = "Available beds cannot be negative")
    private Integer availableBeds;
}
