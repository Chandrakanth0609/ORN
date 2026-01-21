package com.ORN.orn.controller;


import com.ORN.orn.dto.request.ContactRequest;
import com.ORN.orn.dto.response.ContactResponse;
import com.ORN.orn.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactService service;

    @PostMapping
    public ResponseEntity<ContactResponse> submitContact(@Validated @RequestBody ContactRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.submitContact(request));
    }
}
