package com.sai.learningproject.service;

import com.sai.learningproject.dto.PatientDTO;
import com.sai.learningproject.entity.Patient;
import com.sai.learningproject.exception.ResourceNotFoundException;
import com.sai.learningproject.exception.DuplicateResourceException;
import com.sai.learningproject.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {
    
    private final PatientRepository patientRepository;
    
    @Transactional
    public PatientDTO createPatient(PatientDTO patientDTO) {
        // Check for duplicate email
        if (patientDTO.getEmail() != null && patientRepository.existsByEmail(patientDTO.getEmail())) {
            throw new DuplicateResourceException("Patient with email " + patientDTO.getEmail() + " already exists");
        }
        
        // Check for duplicate phone
        if (patientRepository.existsByPhone(patientDTO.getPhone())) {
            throw new DuplicateResourceException("Patient with phone " + patientDTO.getPhone() + " already exists");
        }
        
        Patient patient = convertToEntity(patientDTO);
        Patient savedPatient = patientRepository.save(patient);
        return convertToDTO(savedPatient);
    }
    
    public PatientDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return convertToDTO(patient);
    }
    
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<PatientDTO> searchPatientsByName(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<PatientDTO> getPatientsByBloodGroup(String bloodGroup) {
        return patientRepository.findByBloodGroup(bloodGroup).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public PatientDTO updatePatient(Long id, PatientDTO patientDTO) {
        Patient patient = patientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        
        // Check for duplicate email (excluding current patient)
        if (patientDTO.getEmail() != null && !patientDTO.getEmail().equals(patient.getEmail())) {
            if (patientRepository.existsByEmail(patientDTO.getEmail())) {
                throw new DuplicateResourceException("Patient with email " + patientDTO.getEmail() + " already exists");
            }
        }
        
        // Check for duplicate phone (excluding current patient)
        if (!patientDTO.getPhone().equals(patient.getPhone())) {
            if (patientRepository.existsByPhone(patientDTO.getPhone())) {
                throw new DuplicateResourceException("Patient with phone " + patientDTO.getPhone() + " already exists");
            }
        }
        
        updateEntityFromDTO(patient, patientDTO);
        Patient updatedPatient = patientRepository.save(patient);
        return convertToDTO(updatedPatient);
    }
    
    @Transactional
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }
    
    // Conversion methods
    private PatientDTO convertToDTO(Patient patient) {
        PatientDTO dto = new PatientDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setAge(patient.getAge());
        dto.setGender(patient.getGender());
        dto.setEmail(patient.getEmail());
        dto.setPhone(patient.getPhone());
        dto.setAddress(patient.getAddress());
        dto.setBloodGroup(patient.getBloodGroup());
        dto.setMedicalHistory(patient.getMedicalHistory());
        return dto;
    }
    
    private Patient convertToEntity(PatientDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setEmail(dto.getEmail());
        patient.setPhone(dto.getPhone());
        patient.setAddress(dto.getAddress());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setMedicalHistory(dto.getMedicalHistory());
        return patient;
    }
    
    private void updateEntityFromDTO(Patient patient, PatientDTO dto) {
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setEmail(dto.getEmail());
        patient.setPhone(dto.getPhone());
        patient.setAddress(dto.getAddress());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setMedicalHistory(dto.getMedicalHistory());
    }
}
