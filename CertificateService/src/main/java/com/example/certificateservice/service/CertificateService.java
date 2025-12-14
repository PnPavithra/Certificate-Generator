package com.example.certificateservice.service;

import com.example.certificateservice.entity.Certificate;

public interface CertificateService {
    Certificate generateCertificate(Long studentId);
}
