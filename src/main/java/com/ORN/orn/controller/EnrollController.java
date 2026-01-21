package com.ORN.orn.controller;


import com.ORN.orn.dto.request.EnrollRequest;
import com.ORN.orn.dto.response.EnrollResponse;
import com.ORN.orn.service.EnrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollForm")
@CrossOrigin(origins = "*")
public class EnrollController {

    @Autowired
    private EnrollService service;

    @PostMapping
    public ResponseEntity<EnrollResponse> submitEnroll(@Validated @RequestBody EnrollRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.submitEnrollForm(request));
    }
}

