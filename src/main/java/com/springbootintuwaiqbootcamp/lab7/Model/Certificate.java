package com.springbootintuwaiqbootcamp.lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Certificate {

    @NotEmpty(message = "Certificate ID cannot be empty")
    private String certificateID;

    @NotEmpty(message = "Certificate name cannot be empty")
    private String certificateName;

    @NotEmpty(message = "Student ID cannot be empty")
    private String studentID;

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseID;

    private Boolean issued = false;
}