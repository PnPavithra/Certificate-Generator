package com.example.certificateservice.service;

import com.example.certificateservice.dto.StudentDTO;
import com.example.certificateservice.entity.Certificate;
import com.example.certificateservice.repository.CertificateRepository;
import org.springframework.stereotype.Service;

@Service
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository repo;

    public CertificateServiceImpl(CertificateRepository repo) {
        this.repo = repo;
    }

    @Override
    public Certificate generateCertificate(StudentDTO s) {

        Certificate c = new Certificate();
        c.setStudentName(s.getName());
        c.setEmail(s.getEmail());
        c.setCourse(s.getCourse());
        c.setCollege(s.getCollege());

        // Fake certificate URL (you can replace later with PDF logic)
        c.setCertificateUrl("http://localhost:8082/certificates/" + s.getId() + ".pdf");

        return repo.save(c);
    }
}
