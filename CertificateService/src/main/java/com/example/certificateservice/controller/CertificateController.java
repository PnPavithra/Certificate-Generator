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

    @PostMapping("/request")
    public Certificate createRequest(@RequestParam Long studentId) {
        return service.createCertificateRequest(studentId);
    }

    @PutMapping("/approve/{id}")
    public Certificate approveCertificate(@PathVariable Long id) {
        return service.approveCertificate(id);
    }

    @PutMapping("/reject/{id}")
    public Certificate rejectCertificate(@PathVariable Long id) {
        return service.rejectCertificate(id);
    }

    @GetMapping("/all")
    public java.util.List<Certificate> getAll() {
        return service.getAllCertificates();
    }

    @GetMapping("/student/{studentId}")
    public org.springframework.http.ResponseEntity<?> getByStudent(@PathVariable Long studentId) {
        try {
            return org.springframework.http.ResponseEntity.ok(service.getCertificatesByStudentId(studentId));
        } catch (Exception e) {
            e.printStackTrace();
            return org.springframework.http.ResponseEntity.internalServerError()
                    .body("Error fetching certificates: " + e.getMessage());
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Certificate Service Running!";
    }
}
