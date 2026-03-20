package com.demo.contactapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.contactapp.model.Contact;
import com.demo.contactapp.repository.ContactRepository;
@Service
public class ContactService {
@Autowired
private ContactRepository repo;
public Contact saveContact(Contact s) {
return repo.save(s);
}
public List<Contact> getAllContacts() {
return repo.findAll();
}
public Contact getContactById(int id) {
return repo.findById(id).orElse(null);
}
public void deleteContact(int id) {
repo.deleteById(id);
}
}
