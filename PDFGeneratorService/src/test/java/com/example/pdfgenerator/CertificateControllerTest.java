package com.example.pdfgenerator;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CertificateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void generateCertificate_shouldReturn200() throws Exception {

        String json = """
                {
                  "studentName": "Pavithra",
                  "courseName": "Java",
                  "collegeName": "MSRIT",
                  "issueDate": "2025-01-01",
                  "id": "CERT123"
                }
                """;

        mockMvc.perform(post("/certificate/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());
    }
}
