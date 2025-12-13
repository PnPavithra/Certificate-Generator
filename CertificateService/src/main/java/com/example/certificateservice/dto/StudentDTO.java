package com.example.certificateservice.dto;

public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private String course;
    private String college;

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public String getCollege() {
        return college;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setCollege(String college) {
        this.college = college;
    }
}
