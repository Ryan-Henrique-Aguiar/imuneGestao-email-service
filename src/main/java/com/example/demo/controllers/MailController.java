package com.example.demo.controllers;

import com.example.demo.adapters.producers.MailProducer;
import com.example.demo.dtos.Request;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class MailController {

    private final MailProducer producer;

    public MailController(ObjectMapper mapper, MailProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send-email")
    public ResponseEntity<Void> sendEmail(@RequestBody Request dto) {
        producer.publishEmailMessage(dto.email(), dto.paciente(), dto.data(), dto.hora());
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}