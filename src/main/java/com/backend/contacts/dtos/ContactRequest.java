package com.backend.contacts.dtos;

import jakarta.validation.constraints.NotBlank;

public record ContactRequest(
        @NotBlank(message = "Name is required") String name,
        String email,
        @NotBlank(message = "Phone is required") String phone) {
}