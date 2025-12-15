package com.example.emailservice;

import com.example.emailservice.controller.EmailController;
import com.example.emailservice.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmailController.class)
class EmailControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmailService emailService; // mock the service dependency

    @Test
    void sendEmail_success() throws Exception {
        // Mock the void method to do nothing
        doNothing().when(emailService)
                .sendEmail(
                        "test@example.com",
                        "Test Subject",
                        "Hello world",
                        "dummy content".getBytes(),
                        "file.txt"
                );

        // Create a mock multipart file
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "file.txt",
                MediaType.TEXT_PLAIN_VALUE,
                "dummy content".getBytes()
        );

        // Perform the multipart POST request
        mockMvc.perform(multipart("/email/send")
                        .file(file)
                        .param("to", "test@example.com")
                        .param("subject", "Test Subject")
                        .param("body", "Hello world"))
                .andExpect(status().isOk())
                .andExpect(content().string("Email sent successfully!"));
    }

    @Test
    void testEndpoint_shouldReturnRunningMessage() throws Exception {
        mockMvc.perform(get("/email/test"))
                .andExpect(status().isOk())
                .andExpect(content().string("Email Service Running!"));
    }
}
