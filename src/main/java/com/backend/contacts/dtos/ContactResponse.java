package com.backend.contacts.dtos;

public record ContactResponse(Long id, String name, String email, String phone) {
}