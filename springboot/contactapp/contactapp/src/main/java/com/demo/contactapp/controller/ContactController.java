package com.demo.contactapp.controller;

import com.demo.contactapp.model.Contact;
import com.demo.contactapp.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/contacts")
public class ContactController {
@Autowired
private ContactService service;
@PostMapping
public Contact addContact(@RequestBody Contact s) {
return service.saveContact(s);
}
@GetMapping
public List<Contact> getAll() {
return service.getAllContacts();
}
@GetMapping("/{id}")
public Contact getById(@PathVariable int id) {
return service.getContactById(id);
}
@DeleteMapping("/{id}")
public String delete(@PathVariable int id) {
service.deleteContact(id);
return "Deleted successfully";
}
} 
