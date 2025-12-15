package com.example.certificateservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "EMAIL-SERVICE", url = "http://localhost:8087", path = "/email")
public interface EmailClient {

    @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String sendEmail(@RequestPart("to") String to,
            @RequestPart("subject") String subject,
            @RequestPart("body") String body,
            @RequestPart("file") MultipartFile file);
}
