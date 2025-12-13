package com.example.emailservice.controller;

import com.example.emailservice.dto.EmailDTO;
import com.example.emailservice.service.EmailService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailService service;

    public EmailController(EmailService service) {
        this.service = service;
    }

    @PostMapping("/send")
    public String sendEmail(@RequestBody EmailDTO email) {
        service.sendEmail(email);
        return "Email sent successfully!";
    }

    @GetMapping("/test")
    public String test() {
        return "Email Service Running!";
    }
}