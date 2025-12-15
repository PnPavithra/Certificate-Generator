package com.example.certificateservice;

import com.example.certificateservice.controller.CertificateController;
import com.example.certificateservice.entity.Certificate;
import com.example.certificateservice.service.CertificateService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CertificateController.class)
class CertificateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CertificateService service;

    private Certificate sampleCertificate() {
        Certificate c = new Certificate();
        c.setId(1L);
        c.setStudentId(10L);
        c.setStudentName("Pavithra");
        c.setCourse("CSE");
        c.setCollege("MSRIT");
        c.setEmail("pavi@gmail.com");
        c.setStatus("PENDING");
        return c;
    }

    // TEST 1: Health check
    @Test
    void testEndpoint_ok() throws Exception {
        mockMvc.perform(get("/certificate/test"))
                .andExpect(status().isOk())
                .andExpect(content().string("Certificate Service Running!"));
    }

    // TEST 2: Create certificate request
    @Test
    void createCertificateRequest_ok() throws Exception {
        Mockito.when(service.createCertificateRequest(10L))
                .thenReturn(sampleCertificate());

        mockMvc.perform(post("/certificate/request")
                .param("studentId", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    // TEST 3: Approve certificate
    @Test
    void approveCertificate_ok() throws Exception {
        Certificate approved = sampleCertificate();
        approved.setStatus("APPROVED");

        Mockito.when(service.approveCertificate(1L))
                .thenReturn(approved);

        mockMvc.perform(put("/certificate/approve/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("APPROVED"));
    }

    // TEST 4: Reject certificate
    @Test
    void rejectCertificate_ok() throws Exception {
        Certificate rejected = sampleCertificate();
        rejected.setStatus("REJECTED");

        Mockito.when(service.rejectCertificate(1L))
                .thenReturn(rejected);

        mockMvc.perform(put("/certificate/reject/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("REJECTED"));
    }

    // TEST 5: Get all certificates
    @Test
    void getAllCertificates_ok() throws Exception {
        Mockito.when(service.getAllCertificates())
                .thenReturn(List.of(sampleCertificate()));

        mockMvc.perform(get("/certificate/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
