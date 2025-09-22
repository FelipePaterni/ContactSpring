package com.backend.contacts.mappers;

import com.backend.contacts.dtos.ContactRequest;
import com.backend.contacts.dtos.ContactResponse;
import com.backend.contacts.entities.Contact;

public class ContactMapper {
    public static Contact toEntity(ContactRequest request) {
        return new Contact(
                request.name(),
                request.email(),
                request.phone());
    }

    public static ContactResponse toDTO(Contact contact) {
        return new ContactResponse(
                contact.getId(),
                contact.getName(),
                contact.getEmail(),
                contact.getPhone());
    }
}