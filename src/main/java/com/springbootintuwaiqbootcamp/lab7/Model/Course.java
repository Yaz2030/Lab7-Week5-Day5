package com.springbootintuwaiqbootcamp.lab7.Model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseID;

    @NotEmpty(message = "Course name cannot be empty")
    private String courseName;

    @NotNull(message = "Start date cannot be null")
    @FutureOrPresent(message = "Start date must be in present or future only")
    private LocalDate startDate;

    @NotNull(message = "End date cannot be null")
    @Future(message = "End date must be in future")
    private LocalDate endDate;
}
