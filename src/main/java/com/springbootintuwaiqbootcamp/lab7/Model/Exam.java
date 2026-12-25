package com.springbootintuwaiqbootcamp.lab7.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Exam {

    @NotEmpty(message = "Exam ID cannot be empty")
    private String examID;

    @NotEmpty(message = "Exam name cannot be empty")
    private String examName;

    @NotEmpty(message = "Student ID cannot be empty")
    private String studentID;

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseID;

    @NotNull(message = "Mark cannot be null")
    @Min(value = 0, message = "Mark cannot be less than zero")
    private Double mark;

    private Boolean passed = false;
}