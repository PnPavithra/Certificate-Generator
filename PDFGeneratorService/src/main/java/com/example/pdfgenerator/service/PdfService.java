package com.example.pdfgenerator.service;

import com.example.pdfgenerator.model.CertificateData;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
// import org.openhtmltopdf.pdf.ITextRenderer;

import java.nio.charset.StandardCharsets;

@Service
public class PdfService {

    private final TemplateService templateService;

    public PdfService(TemplateService templateService) {
        this.templateService = templateService;
    }

    public byte[] generateCertificate(CertificateData data) throws Exception {

        String html = new String(
                new ClassPathResource("templates/certificate.html")
                        .getInputStream()
                        .readAllBytes(),
                StandardCharsets.UTF_8);

        html = templateService.populateTemplate(html, data);

        try (java.io.ByteArrayOutputStream os = new java.io.ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();
            return os.toByteArray();
        }
    }
}
