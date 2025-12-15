package com.example.certificateservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PDF-GENERATOR-SERVICE", url = "http://localhost:8088", path = "/certificate")
public interface PdfClient {

    @PostMapping(value = "/generate", consumes = MediaType.APPLICATION_JSON_VALUE)
    byte[] generateCertificate(@RequestBody Object certificateData);
}
