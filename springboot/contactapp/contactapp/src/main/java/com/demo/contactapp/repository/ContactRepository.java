package com.demo.contactapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.contactapp.model.Contact;
public interface ContactRepository extends JpaRepository<Contact, Integer> {
}
