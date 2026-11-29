package com.example.paitent_service.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class PatientRequestDto {

    @NotBlank(message = "Name is required")
    @Size(max = 100 , message = "Max 100 character required")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "Enter a valid Email")
    private String email;

    @NotBlank( message = "Address is required")
    private String address;

    @NotBlank(message = "Date of Birth is required")
    private String dateOfBirth;

    @NotBlank(message = "Registered Date is required")
    private String registeredDate;

}
