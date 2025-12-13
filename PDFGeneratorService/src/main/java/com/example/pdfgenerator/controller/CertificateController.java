package com.example.pdfgenerator.controller;

import com.example.pdfgenerator.model.CertificateData;
import com.example.pdfgenerator.service.PdfService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    private final PdfService pdfService;

    public CertificateController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @PostMapping(value = "/generate", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generateCertificate(
            @RequestBody CertificateData data) throws Exception {

        String filePath = pdfService.generateCertificate(data);
        byte[] pdfBytes = Files.readAllBytes(Paths.get(filePath));

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header("Content-Disposition", "inline; filename=certificate.pdf")
                .body(pdfBytes);
    }
}
