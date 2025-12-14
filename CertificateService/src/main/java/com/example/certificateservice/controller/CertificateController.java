package com.example.certificateservice.controller;

import com.example.certificateservice.entity.Certificate;
import com.example.certificateservice.service.CertificateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    private final CertificateService service;

    public CertificateController(CertificateService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public Certificate createCertificate(@RequestParam Long studentId) {
        return service.generateCertificate(studentId);
    }

    @GetMapping("/test")
    public String test() {
        return "Certificate Service Running!";
    }
}
