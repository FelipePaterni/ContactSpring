package com.backend.contacts.controlles;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.backend.contacts.dtos.ContactRequest;
import com.backend.contacts.dtos.ContactResponse;
import com.backend.contacts.services.ContactService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("contacts")
public class ContactController {
    @Autowired
    private ContactService service;

    @GetMapping
    public ResponseEntity<List<ContactResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<ContactResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ContactResponse> save(@Valid @RequestBody ContactRequest request) {
        ContactResponse newContact = service.save(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newContact.id())
                .toUri();
        return ResponseEntity.created(location).body(newContact);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> update(@Valid @RequestBody ContactRequest request,@PathVariable long id) {
        service.update(request, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
