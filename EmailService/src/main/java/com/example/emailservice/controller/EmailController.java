package com.example.emailservice.controller;

import com.example.emailservice.service.EmailService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailService service;

    public EmailController(EmailService service) {
        this.service = service;
    }

    @PostMapping(value = "/send", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public String sendEmail(@RequestPart("to") String to,
            @RequestPart("subject") String subject,
            @RequestPart("body") String body,
            @RequestPart("file") org.springframework.web.multipart.MultipartFile file) throws java.io.IOException {
        service.sendEmail(to, subject, body, file.getBytes(), file.getOriginalFilename());
        return "Email sent successfully!";
    }

    @GetMapping("/test")
    public String test() {
        return "Email Service Running!";
    }
}