package com.example.certificateservice.service;

import com.example.certificateservice.entity.Certificate;
import java.util.List;

public interface CertificateService {
    Certificate createCertificateRequest(Long studentId);

    Certificate approveCertificate(Long id);

    Certificate rejectCertificate(Long id);

    List<Certificate> getAllCertificates();

    List<Certificate> getCertificatesByStudentId(Long studentId);
}
