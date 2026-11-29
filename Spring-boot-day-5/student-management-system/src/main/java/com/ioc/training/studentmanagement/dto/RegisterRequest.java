package com.ioc.training.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "Name is required") String name,
    @NotBlank @Email(message = "Enter a valid email") String email,
    @NotBlank @Size(min = 8, message = "Password must contain at least 8 characters") String password
) {}
