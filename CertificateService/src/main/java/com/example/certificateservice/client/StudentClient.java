package com.example.certificateservice.client;

import com.example.certificateservice.dto.StudentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "STUDENT-SERVICE", url = "http://localhost:8081", path = "/students")
public interface StudentClient {

    @GetMapping("/{id}")
    StudentDTO getStudentById(@PathVariable("id") Long id);
}
