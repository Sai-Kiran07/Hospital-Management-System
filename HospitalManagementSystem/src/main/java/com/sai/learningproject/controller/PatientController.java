package com.sai.learningproject.controller;

import com.sai.learningproject.dto.PatientDTO;
import com.sai.learningproject.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Tag(name = "Patient Management", description = "APIs for managing patient records including registration, updates, and search")
public class PatientController {
    
    private final PatientService patientService;
    
    @PostMapping
    @Operation(summary = "Register new patient", description = "Creates a new patient record in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Patient created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "409", description = "Patient with email/phone already exists")
    })
    public ResponseEntity<PatientDTO> createPatient(@Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO createdPatient = patientService.createPatient(patientDTO);
        return new ResponseEntity<>(createdPatient, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID", description = "Retrieves a patient's details by their unique ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Patient found"),
        @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    public ResponseEntity<PatientDTO> getPatientById(
            @Parameter(description = "Patient ID", required = true) @PathVariable Long id) {
        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }
    
    @GetMapping
    @Operation(summary = "Get all patients", description = "Retrieves a list of all registered patients")
    @ApiResponse(responseCode = "200", description = "List of patients retrieved successfully")
    public ResponseEntity<List<PatientDTO>> getAllPatients() {
        List<PatientDTO> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search patients by name", description = "Search for patients using partial name match (case-insensitive)")
    @ApiResponse(responseCode = "200", description = "Search results returned")
    public ResponseEntity<List<PatientDTO>> searchPatients(
            @Parameter(description = "Patient name to search", required = true) @RequestParam String name) {
        List<PatientDTO> patients = patientService.searchPatientsByName(name);
        return ResponseEntity.ok(patients);
    }
    
    @GetMapping("/blood-group/{bloodGroup}")
    @Operation(summary = "Get patients by blood group", description = "Retrieves all patients with a specific blood group")
    @ApiResponse(responseCode = "200", description = "Patients with specified blood group")
    public ResponseEntity<List<PatientDTO>> getPatientsByBloodGroup(
            @Parameter(description = "Blood group (e.g., O+, A-, AB+)", required = true) @PathVariable String bloodGroup) {
        List<PatientDTO> patients = patientService.getPatientsByBloodGroup(bloodGroup);
        return ResponseEntity.ok(patients);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update patient details", description = "Updates an existing patient's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Patient updated successfully"),
        @ApiResponse(responseCode = "404", description = "Patient not found"),
        @ApiResponse(responseCode = "409", description = "Email/Phone already in use")
    })
    public ResponseEntity<PatientDTO> updatePatient(
            @Parameter(description = "Patient ID", required = true) @PathVariable Long id, 
            @Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO updatedPatient = patientService.updatePatient(id, patientDTO);
        return ResponseEntity.ok(updatedPatient);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete patient", description = "Permanently removes a patient record from the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Patient deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    public ResponseEntity<Void> deletePatient(
            @Parameter(description = "Patient ID", required = true) @PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}

