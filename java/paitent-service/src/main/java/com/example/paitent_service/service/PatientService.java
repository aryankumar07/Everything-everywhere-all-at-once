package com.example.paitent_service.service;

import billing.BillingResponse;
import com.example.paitent_service.dto.PatientRequestDto;
import com.example.paitent_service.dto.PatientResponseDto;
import com.example.paitent_service.dto.PatientUpdateDto;
import com.example.paitent_service.exception.EmailAlreadyExistsException;
import com.example.paitent_service.exception.PatientNotFoundException;
import com.example.paitent_service.grpc.BillingServiceGrpcClient;
import com.example.paitent_service.mapper.PatientMapper;
import com.example.paitent_service.model.Patient;
import com.example.paitent_service.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final BillingServiceGrpcClient billingServiceGrpcClient;

    public List<PatientResponseDto> getPatients() {
        List<Patient> patients =  patientRepository.findAll();
        List<PatientResponseDto> patientResponseDtos = patients
                .stream()
                .map(patient ->
                        PatientMapper.toDto(patient))
                .toList();
        return patientResponseDtos;
    }

    @Transactional
    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {

        if(patientRepository.existsByEmail(patientRequestDto.getEmail())) {
            throw new EmailAlreadyExistsException("Email Already present" + patientRequestDto.getEmail());
        }

        Patient patient = PatientMapper.toPatient(patientRequestDto);
        Patient savedPatient = patientRepository.save(patient);

        BillingResponse response = billingServiceGrpcClient.createBillingAccount(savedPatient.getId().toString() , savedPatient.getName() , savedPatient.getEmail());

        log.info("Billing Account created , Id : {}" , response.getAccountId());

        return PatientMapper.toDto(savedPatient);
    }

    @Transactional
    public PatientResponseDto updatePatient(UUID id, PatientUpdateDto patientUpdateDto) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("No Such Patient Exists with UUID " + id));

        if (patientUpdateDto.getName() != null) {
            patient.setName(patientUpdateDto.getName());
        }
        if (patientUpdateDto.getAddress() != null) {
            patient.setAddress(patientUpdateDto.getAddress());
        }
        if (patientUpdateDto.getDateOfBirth() != null) {
            patient.setDateOfBirth(LocalDate.parse(patientUpdateDto.getDateOfBirth()));
        }

        return PatientMapper.toDto(patientRepository.save(patient));
    }

    @Transactional
    public void deletePatient(UUID id) {
        if(!patientRepository.existsById(id)) {
            throw new PatientNotFoundException("No Suchpatient Exists with id" + id);
        }
        patientRepository.deleteById(id);
    }

}
