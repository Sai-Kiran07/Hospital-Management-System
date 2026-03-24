package com.sai.learningproject.controller;

import com.sai.learningproject.dto.AppointmentDTO;
import com.sai.learningproject.enums.AppointmentStatus;
import com.sai.learningproject.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment Management", description = "APIs for booking, managing, and tracking patient appointments with doctors")
public class AppointmentController {
    
    private final AppointmentService appointmentService;
    
    @PostMapping
    @Operation(summary = "Book new appointment", description = "Creates a new appointment. System checks doctor availability before booking.")
    @ApiResponse(responseCode = "201", description = "Appointment booked successfully")
    @ApiResponse(responseCode = "400", description = "Doctor is already booked for this time slot")
    public ResponseEntity<AppointmentDTO> createAppointment(@Valid @RequestBody AppointmentDTO appointmentDTO) {
        AppointmentDTO createdAppointment = appointmentService.createAppointment(appointmentDTO);
        return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get appointment details", description = "Retrieves appointment details by ID")
    public ResponseEntity<AppointmentDTO> getAppointmentById(@PathVariable Long id) {
        AppointmentDTO appointment = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(appointment);
    }
    
    @GetMapping
    @Operation(summary = "Get all appointments", description = "Retrieves all appointments in the system")
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        List<AppointmentDTO> appointments = appointmentService.getAllAppointments();
        return ResponseEntity.ok(appointments);
    }
    
    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get patient's appointments", description = "Retrieves all appointments for a specific patient")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByPatient(
            @Parameter(description = "Patient ID") @PathVariable Long patientId) {
        List<AppointmentDTO> appointments = appointmentService.getAppointmentsByPatient(patientId);
        return ResponseEntity.ok(appointments);
    }
    
    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get doctor's appointments", description = "Retrieves all appointments for a specific doctor")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByDoctor(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        List<AppointmentDTO> appointments = appointmentService.getAppointmentsByDoctor(doctorId);
        return ResponseEntity.ok(appointments);
    }
    
    @GetMapping("/status/{status}")
    @Operation(summary = "Filter appointments by status", description = "Get appointments with specific status (SCHEDULED, CONFIRMED, COMPLETED, CANCELLED)")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByStatus(@PathVariable AppointmentStatus status) {
        List<AppointmentDTO> appointments = appointmentService.getAppointmentsByStatus(status);
        return ResponseEntity.ok(appointments);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update appointment", description = "Updates appointment details like symptoms, diagnosis, prescription")
    public ResponseEntity<AppointmentDTO> updateAppointment(
            @PathVariable Long id, 
            @Valid @RequestBody AppointmentDTO appointmentDTO) {
        AppointmentDTO updatedAppointment = appointmentService.updateAppointment(id, appointmentDTO);
        return ResponseEntity.ok(updatedAppointment);
    }
    
    @PutMapping("/{id}/cancel")
    @Operation(summary = "Cancel appointment", description = "Cancels an appointment and updates status to CANCELLED")
    public ResponseEntity<AppointmentDTO> cancelAppointment(@PathVariable Long id) {
        AppointmentDTO cancelledAppointment = appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(cancelledAppointment);
    }
    
    @PutMapping("/{id}/complete")
    @Operation(summary = "Complete appointment", description = "Marks appointment as completed with diagnosis and prescription")
    public ResponseEntity<AppointmentDTO> completeAppointment(
            @PathVariable Long id,
            @RequestBody Map<String, String> details) {
        String diagnosis = details.get("diagnosis");
        String prescription = details.get("prescription");
        AppointmentDTO completedAppointment = appointmentService.completeAppointment(id, diagnosis, prescription);
        return ResponseEntity.ok(completedAppointment);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete appointment", description = "Permanently deletes an appointment record")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
