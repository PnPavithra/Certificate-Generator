package com.example.emailservice;

import com.example.emailservice.controller.EmailController;
import com.example.emailservice.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EmailControllerSimpleTest {

    // Manual fake service (NO Mockito)
    static class FakeEmailService extends EmailService {

        FakeEmailService() {
            super(null); // JavaMailSender not needed
        }

        @Override
        public void sendEmail(String to, String subject, String body,
                              byte[] attachment, String filename) {
            // Do nothing (fake implementation)
        }
    }

    @Test
    void sendEmail_shouldReturnSuccessMessage() throws Exception {

        EmailService fakeService = new FakeEmailService();
        EmailController controller = new EmailController(fakeService);

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "test.txt",
                        "text/plain",
                        "hello".getBytes()
                );

        String response = controller.sendEmail(
                "test@example.com",
                "Test Subject",
                "Hello",
                file
        );

        assertEquals("Email sent successfully!", response);
    }

    @Test
    void testEndpoint_shouldReturnRunningMessage() {

        EmailController controller =
                new EmailController(new FakeEmailService());

        String response = controller.test();

        assertEquals("Email Service Running!", response);
    }
}
