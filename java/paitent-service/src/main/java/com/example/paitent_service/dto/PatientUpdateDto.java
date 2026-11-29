package com.example.paitent_service.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PatientUpdateDto {

    @Size(max = 100, message = "Max 100 characters")
    @Pattern(regexp = ".*\\S.*", message = "Name cannot be blank")
    private String name;

    @Pattern(regexp = ".*\\S.*", message = "Address cannot be blank")
    private String address;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "Date of birth must be yyyy-MM-dd")
    private String dateOfBirth;

}
