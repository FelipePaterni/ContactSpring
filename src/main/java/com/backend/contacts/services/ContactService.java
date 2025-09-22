package com.backend.contacts.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.contacts.dtos.ContactRequest;
import com.backend.contacts.dtos.ContactResponse;
import com.backend.contacts.entities.Contact;
import com.backend.contacts.mappers.ContactMapper;
import com.backend.contacts.repositories.ContactRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    public List<ContactResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(ContactMapper::toDTO)
                .toList();
    }

    public ContactResponse getById(long id) {
        return repository.findById(id).map(ContactMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Contato não cadastrado"));
    }

    public ContactResponse save(ContactRequest request) {
        Contact contact = ContactMapper.toEntity(request);
        Contact savedContact = repository.save(contact);
        return ContactMapper.toDTO(savedContact);
    }

    public void update(ContactRequest request, long id) {
        Contact auxContact = repository.getReferenceById(id);
        auxContact.setName(request.name());
        auxContact.setEmail(request.email());
        auxContact.setPhone(request.phone());
        repository.save(auxContact);
    }

    public void delete(long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else
            throw new EntityNotFoundException("Contato não cadastrado");
    }

}
