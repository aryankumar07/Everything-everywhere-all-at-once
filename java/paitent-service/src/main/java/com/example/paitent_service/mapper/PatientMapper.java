package com.example.paitent_service.mapper;

import com.example.paitent_service.dto.PatientRequestDto;
import com.example.paitent_service.dto.PatientResponseDto;
import com.example.paitent_service.model.Patient;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PatientMapper {

    public static PatientResponseDto toDto(Patient patient) {
        PatientResponseDto patientResponseDto= new PatientResponseDto();

        patientResponseDto.setId(patient.getId().toString());
        patientResponseDto.setName(patient.getName());
        patientResponseDto.setEmail(patient.getEmail());
        patientResponseDto.setAddress(patient.getAddress());
        patientResponseDto.setDateOfBirth(patient.getDateOfBirth().toString());
        patientResponseDto.setRegisteredDate(patient.getRegisteredDate().toString());

        return  patientResponseDto;
    }

    public static Patient toPatient(PatientRequestDto patientRequestDto) {
        Patient patient = new Patient();

        patient.setName(patientRequestDto.getName());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setEmail(patientRequestDto.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDto.getRegisteredDate()));

        return patient;
    }


}
