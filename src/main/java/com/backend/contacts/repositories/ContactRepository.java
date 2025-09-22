package com.backend.contacts.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.contacts.entities.Contact;

public interface ContactRepository extends JpaRepository<Contact,Long>{
    
}
