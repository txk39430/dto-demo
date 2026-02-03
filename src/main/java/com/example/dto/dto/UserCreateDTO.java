package com.example.dto.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserCreateDTO {

    @NotNull(message = "Name cannot be null")
    @Size(min = 2, max = 50, message = "firstName must be 2-50 characters")
    private String firstName;

    @NotNull(message = "Name cannot be null")
    @Size(min = 2, max = 50, message = "lastName must be 2-50 characters")
    private String lastName;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 100, message = "password must be 6-100 characters")
    private String password;

    @Positive(message = "locationId must be positive")
    private long locationId;
}
