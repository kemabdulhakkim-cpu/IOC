package com.ioc.training.studentmanagement.dto;

public record AuthResponse(String token, String tokenType, String email, String message) {}
