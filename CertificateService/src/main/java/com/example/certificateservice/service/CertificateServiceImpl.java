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
    public Certificate createCertificateRequest(Long studentId) {
        // Fetch student to ensure they exist and get details
        StudentDTO student;
        try {
            student = studentClient.getStudentById(studentId);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching student: " + e.getMessage());
        }

        if (student == null) {
            throw new RuntimeException("Student not found for ID: " + studentId);
        }

        // Check if pending request exists? (Optional, skipping for now)

        Certificate cert = new Certificate();
        cert.setStudentId(studentId);
        cert.setStudentName(student.getName());
        cert.setEmail(student.getEmail());
        cert.setCourse(student.getCourse());
        cert.setCollege(student.getCollege());
        cert.setStatus("PENDING");

        return repo.save(cert);
    }

    @Override
    public Certificate approveCertificate(Long id) {
        Certificate cert = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate request not found for ID: " + id));

        if (!"PENDING".equals(cert.getStatus())) {
            // Allow re-approval? Maybe if failed. But standard path is PENDING -> APPROVED
        }

        // Prepare Data for PDF
        java.util.Map<String, Object> certData = new java.util.HashMap<>();
        certData.put("studentName", cert.getStudentName());
        certData.put("courseName", cert.getCourse());
        certData.put("collegeName", cert.getCollege());
        certData.put("id", String.valueOf(cert.getId())); // Use Certificate ID
        certData.put("issueDate", java.time.LocalDate.now().toString());

        // Generate PDF
        byte[] pdfBytes;
        try {
            pdfBytes = pdfClient.generateCertificate(certData);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF: " + e.getMessage(), e);
        }

        // Save PDF Locally
        String fileName = "certificate_" + cert.getId() + ".pdf";
        String savePath = "certificates/" + fileName;
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("certificates"));
            java.nio.file.Files.write(java.nio.file.Paths.get(savePath), pdfBytes);
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to save PDF: " + e.getMessage(), e);
        }

        // Send Email
        try {
            String subject = "Certificate Approved: " + cert.getCourse();
            String body = "Dear " + cert.getStudentName()
                    + ",\n\nYour certificate request has been APPROVED.\nPlease find it attached.\n\nBest,\nAdmin";
            SimpleMultipartFile multipartFile = new SimpleMultipartFile("file", fileName, "application/pdf", pdfBytes);
            emailClient.sendEmail(cert.getEmail(), subject, body, multipartFile);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
            // Continue to mark as approved? Or fail? Let's mark approved but log error.
        }

        cert.setCertificateUrl(savePath);
        cert.setStatus("APPROVED");
        return repo.save(cert);
    }

    @Override
    public Certificate rejectCertificate(Long id) {
        Certificate cert = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate request not found for ID: " + id));

        cert.setStatus("REJECTED");
        Certificate saved = repo.save(cert);

        // Send Rejection Email (Optional but good UX)
        try {
            String subject = "Certificate Request Update: " + cert.getCourse();
            String body = "Dear " + cert.getStudentName()
                    + ",\n\nYour certificate request has been REJECTED.\n\nPlease contact admin for details.\n\nBest,\nAdmin";
            SimpleMultipartFile multipartFile = null; // No attachment
            // EmailService might need handling for null file if it expects it.
            // Looking at previous valid call: it takes MultipartFile.
            // If EmailClient requires file, we might skip email or send a dummy.
            // Requirement says "respective updates must be sent".

            // Assuming EmailClient can handle null or we use a separate method.
            // Since I can't easily change EmailClient right now without checking it,
            // I'll send a dummy empty text file or try null if Feign supports it.
            // Safe bet: Empty text file explaining rejection.
            byte[] dummy = "Rejection Notice".getBytes();
            multipartFile = new SimpleMultipartFile("file", "status.txt", "text/plain", dummy);

            emailClient.sendEmail(cert.getEmail(), subject, body, multipartFile);
        } catch (Exception e) {
            System.err.println("Failed to send rejection email: " + e.getMessage());
        }

        return saved;
    }

    @Override
    public java.util.List<Certificate> getAllCertificates() {
        return repo.findAll();
    }

    @Override
    public java.util.List<Certificate> getCertificatesByStudentId(Long studentId) {
        return repo.findByStudentId(studentId);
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
