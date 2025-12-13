package com.example.pdfgenerator.service;

import com.example.pdfgenerator.model.CertificateData;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class PdfService {

    private final TemplateService templateService;

    public PdfService(TemplateService templateService) {
        this.templateService = templateService;
    }

    public String generateCertificate(CertificateData data) throws Exception {

        String html = new String(
                new ClassPathResource("templates/certificate.html")
                        .getInputStream()
                        .readAllBytes(),
                StandardCharsets.UTF_8
        );

        html = templateService.populateTemplate(html, data);

        Files.createDirectories(Paths.get("certificates"));

        String filePath = "certificates/certificate_" + data.getStudentName() + ".pdf";

        try (OutputStream os = new FileOutputStream(filePath)) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();
        }

        return filePath;
    }
}
