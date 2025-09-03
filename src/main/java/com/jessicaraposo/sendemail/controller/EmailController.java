package com.jessicaraposo.sendemail.controller;

import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import com.jessicaraposo.sendemail.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/emails")
public class EmailController {

    private final EmailService service;

    public EmailController(EmailService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Void> send(@Valid @RequestBody EmailRequestDTO request) {
        service.process(request);
        return ResponseEntity.noContent().build(); // 204
    }
}
