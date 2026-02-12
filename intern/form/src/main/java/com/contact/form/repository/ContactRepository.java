package com.contact.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contact.form.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
