package com.orgo.orgo_backend.controller;

import com.orgo.orgo_backend.model.Contact;
import com.orgo.orgo_backend.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    // Submit contact form
    @PostMapping
    public ResponseEntity<?> submitContact(@RequestBody Contact contact) {
        contactRepository.save(contact);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Message received! We will contact you soon.");
        return ResponseEntity.ok(response);
    }

    // Get all messages (admin)
    @GetMapping
    public List<Contact> getAllMessages() {
        return contactRepository.findAll();
    }
}