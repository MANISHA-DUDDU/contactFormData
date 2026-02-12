package com.contact.form.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.contact.form.entity.Contact; // <-- use entity
import com.contact.form.repository.ContactRepository;

@RestController
public class FormController {

    private final ContactRepository repository;

    public FormController(ContactRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/contact")
    public Contact handleContact(@RequestBody Contact contact) {
        return repository.save(contact); // <-- saves to DB
    }
}
