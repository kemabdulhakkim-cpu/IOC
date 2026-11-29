package com.ioc.training.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequest(
    @NotBlank(message = "Student name is required") String name,
    @NotBlank @Email(message = "Enter a valid email") String email,
    @NotBlank(message = "Course is required") String course,
    @NotNull @Min(value = 1, message = "Age must be positive") Integer age
) {}
