package com.example.certificateservice.repository;

import com.example.certificateservice.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    java.util.List<Certificate> findByStudentId(Long studentId);
}
