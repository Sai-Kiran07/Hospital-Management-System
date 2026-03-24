package com.sai.learningproject.service;

import com.sai.learningproject.dto.DepartmentDTO;
import com.sai.learningproject.entity.Department;
import com.sai.learningproject.exception.ResourceNotFoundException;
import com.sai.learningproject.exception.DuplicateResourceException;
import com.sai.learningproject.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    
    private final DepartmentRepository departmentRepository;
    
    @Transactional
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        if (departmentRepository.existsByName(departmentDTO.getName())) {
            throw new DuplicateResourceException("Department with name " + departmentDTO.getName() + " already exists");
        }
        
        Department department = convertToEntity(departmentDTO);
        Department savedDepartment = departmentRepository.save(department);
        return convertToDTO(savedDepartment);
    }
    
    public DepartmentDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return convertToDTO(department);
    }
    
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public DepartmentDTO updateDepartment(Long id, DepartmentDTO departmentDTO) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        
        if (!departmentDTO.getName().equals(department.getName())) {
            if (departmentRepository.existsByName(departmentDTO.getName())) {
                throw new DuplicateResourceException("Department with name " + departmentDTO.getName() + " already exists");
            }
        }
        
        updateEntityFromDTO(department, departmentDTO);
        Department updatedDepartment = departmentRepository.save(department);
        return convertToDTO(updatedDepartment);
    }
    
    @Transactional
    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }
    
    @Transactional
    public DepartmentDTO allocateBed(Long id) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        
        if (department.getAvailableBeds() <= 0) {
            throw new IllegalStateException("No beds available in department: " + department.getName());
        }
        
        department.setAvailableBeds(department.getAvailableBeds() - 1);
        Department updatedDepartment = departmentRepository.save(department);
        return convertToDTO(updatedDepartment);
    }
    
    @Transactional
    public DepartmentDTO releaseBed(Long id) {
        Department department = departmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        
        if (department.getAvailableBeds() >= department.getTotalBeds()) {
            throw new IllegalStateException("All beds are already available");
        }
        
        department.setAvailableBeds(department.getAvailableBeds() + 1);
        Department updatedDepartment = departmentRepository.save(department);
        return convertToDTO(updatedDepartment);
    }
    
    private DepartmentDTO convertToDTO(Department department) {
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setDescription(department.getDescription());
        dto.setHeadOfDepartment(department.getHeadOfDepartment());
        dto.setTotalBeds(department.getTotalBeds());
        dto.setAvailableBeds(department.getAvailableBeds());
        return dto;
    }
    
    private Department convertToEntity(DepartmentDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        department.setHeadOfDepartment(dto.getHeadOfDepartment());
        department.setTotalBeds(dto.getTotalBeds());
        department.setAvailableBeds(dto.getAvailableBeds() != null ? dto.getAvailableBeds() : dto.getTotalBeds());
        return department;
    }
    
    private void updateEntityFromDTO(Department department, DepartmentDTO dto) {
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        department.setHeadOfDepartment(dto.getHeadOfDepartment());
        department.setTotalBeds(dto.getTotalBeds());
        department.setAvailableBeds(dto.getAvailableBeds());
    }
}
