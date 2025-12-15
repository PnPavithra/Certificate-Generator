package com.example.StudentService;

import com.example.StudentService.controller.StudentController;
import com.example.StudentService.entity.Student;
import com.example.StudentService.repository.StudentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository repo;

    @Autowired
    private ObjectMapper objectMapper;

    // TEST 1: Add student
    @Test
    void addStudent_ok() throws Exception {
        Student student = new Student(
                "Pavithra",
                "pavi@gmail.com",
                "MSRIT",
                "CSE"
        );

        Mockito.when(repo.save(Mockito.any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pavithra"));
    }

    // TEST 2: Get all students
    @Test
    void getAllStudents_ok() throws Exception {
        Mockito.when(repo.findAll())
                .thenReturn(List.of(
                        new Student("A", "a@gmail.com", "MSRIT", "CSE"),
                        new Student("B", "b@gmail.com", "MSRIT", "ISE")
                ));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    // TEST 3: Get student by ID
    @Test
    void getStudentById_ok() throws Exception {
        Student student = new Student(
                "Pavithra",
                "pavi@gmail.com",
                "MSRIT",
                "CSE"
        );

        Mockito.when(repo.findById(1L))
                .thenReturn(Optional.of(student));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course").value("CSE"));
    }
}
