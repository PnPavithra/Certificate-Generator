package com.example.certificateservice.service;

import com.example.certificateservice.dto.StudentDTO;
import com.example.certificateservice.entity.Certificate;
import com.example.certificateservice.repository.CertificateRepository;
import org.springframework.stereotype.Service;

@Service
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository repo;
    private final com.example.certificateservice.client.StudentClient studentClient;
    private final com.example.certificateservice.client.PdfClient pdfClient;
    private final com.example.certificateservice.client.EmailClient emailClient;

    public CertificateServiceImpl(CertificateRepository repo,
            com.example.certificateservice.client.StudentClient studentClient,
            com.example.certificateservice.client.PdfClient pdfClient,
            com.example.certificateservice.client.EmailClient emailClient) {
        this.repo = repo;
        this.studentClient = studentClient;
        this.pdfClient = pdfClient;
        this.emailClient = emailClient;
    }

    @Override
    public Certificate generateCertificate(Long studentId) {

        // 1. Fetch Student
        StudentDTO student;
        try {
            student = studentClient.getStudentById(studentId);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Detailed Error: Failed to fetch student with ID " + studentId + ". Cause: " + e.getMessage(), e);
        }

        if (student == null) {
            throw new RuntimeException("Detailed Error: Student not found with ID: " + studentId);
        }

        // 2. Prepare Data for PDF
        java.util.Map<String, Object> certData = new java.util.HashMap<>();
        certData.put("studentName", student.getName());
        certData.put("courseName", student.getCourse());
        certData.put("collegeName", student.getCollege());
        certData.put("id", String.valueOf(student.getId()));
        certData.put("issueDate", java.time.LocalDate.now().toString());

        // 3. Generate PDF
        byte[] pdfBytes;
        try {
            pdfBytes = pdfClient.generateCertificate(certData);
        } catch (Exception e) {
            throw new RuntimeException("Detailed Error: Failed to generate PDF. Cause: " + e.getMessage(), e);
        }

        // 4. Save PDF Locally
        String fileName = "certificate_" + student.getId() + ".pdf";
        String savePath = "certificates/" + fileName;
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("certificates"));
            java.nio.file.Files.write(java.nio.file.Paths.get(savePath), pdfBytes);
        } catch (java.io.IOException e) {
            throw new RuntimeException("Detailed Error: Failed to save PDF locally. Cause: " + e.getMessage(), e);
        }

        // 5. Send Email
        try {
            String subject = "Your Certificate for " + student.getCourse();
            String body = "Dear " + student.getName() + ",\n\nPlease find attached your certificate.\n\nBest,\nAdmin";
            SimpleMultipartFile multipartFile = new SimpleMultipartFile("file", fileName, "application/pdf", pdfBytes);
            emailClient.sendEmail(student.getEmail(), subject, body, multipartFile);
        } catch (Exception e) {
            // Log but don't fail transaction completely? Or fail? Requirement says "Treat
            // as final year project", usually atomic.
            // But let's fail to show error.
            throw new RuntimeException("Detailed Error: Failed to send email. Cause: " + e.getMessage(), e);
        }

        // 6. Save Metadata
        Certificate c = new Certificate();
        c.setStudentName(student.getName());
        c.setEmail(student.getEmail());
        c.setCourse(student.getCourse());
        c.setCollege(student.getCollege());
        c.setCertificateUrl(savePath);

        return repo.save(c);
    }

    // Minimal MultipartFile implementation for Feign
    private static class SimpleMultipartFile implements org.springframework.web.multipart.MultipartFile {
        private final String name;
        private final String originalFilename;
        private final String contentType;
        private final byte[] content;

        public SimpleMultipartFile(String name, String originalFilename, String contentType, byte[] content) {
            this.name = name;
            this.originalFilename = originalFilename;
            this.contentType = contentType;
            this.content = content;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getOriginalFilename() {
            return originalFilename;
        }

        @Override
        public String getContentType() {
            return contentType;
        }

        @Override
        public boolean isEmpty() {
            return content.length == 0;
        }

        @Override
        public long getSize() {
            return content.length;
        }

        @Override
        public byte[] getBytes() throws java.io.IOException {
            return content;
        }

        @Override
        public java.io.InputStream getInputStream() throws java.io.IOException {
            return new java.io.ByteArrayInputStream(content);
        }

        @Override
        public void transferTo(java.io.File dest) throws java.io.IOException, IllegalStateException {
            java.nio.file.Files.write(dest.toPath(), content);
        }
    }
}
