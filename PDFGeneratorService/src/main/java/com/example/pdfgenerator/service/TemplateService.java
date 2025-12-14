package com.example.pdfgenerator.service;

import com.example.pdfgenerator.model.CertificateData;
import org.springframework.stereotype.Service;

@Service
public class TemplateService {

    public String populateTemplate(String html, CertificateData data) {

        return html
                .replace("{{NAME}}", data.getStudentName())
                .replace("{{COURSE}}", data.getCourseName())
                .replace("{{COLLEGE}}", data.getCollegeName())
                .replace("{{DATE}}", data.getIssueDate())
                .replace("{{ID}}", data.getId());
    }
}
