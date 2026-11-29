package com.example.paitent_service.controller;

import com.example.paitent_service.dto.PatientRequestDto;
import com.example.paitent_service.dto.PatientResponseDto;
import com.example.paitent_service.dto.PatientUpdateDto;
import com.example.paitent_service.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@Tag(name = "Patient" , description = "Patient Managment API ")
@RequiredArgsConstructor
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    @Operation(summary = "Fetching all the patients")
    public ResponseEntity<List<PatientResponseDto>> getPatients() {

        List<PatientResponseDto> patientResponseDtos = patientService.getPatients();

        return ResponseEntity.ok().body(patientResponseDtos);
    }

    @PostMapping
    @Operation(summary = "Create a new Patient")
    public ResponseEntity<PatientResponseDto> createPatient(@Valid @RequestBody PatientRequestDto patientRequestDto) {

        PatientResponseDto patientResponseDto = patientService.createPatient(patientRequestDto);

        return ResponseEntity.ok().body(patientResponseDto);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update An Existing Patient")
    public ResponseEntity<PatientResponseDto> updatePatient(@PathVariable UUID id, @Valid @RequestBody PatientUpdateDto patientUpdateDto) {

        PatientResponseDto updatedPatient = patientService.updatePatient(id, patientUpdateDto);

        return ResponseEntity.ok().body(updatedPatient);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete The Patient Record")
    public ResponseEntity<Map<String, String>> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.ok().body(Map.of("message" , "user deleted"));
    }

}
