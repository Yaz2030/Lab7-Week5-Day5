package com.springbootintuwaiqbootcamp.lab7.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    @NotEmpty(message = "ID cannot be empty")
    private String studentID;

    @NotEmpty(message = "Name cannot be empty")
    private String name;


    @NotNull(message = "Age cannot be null")
    @Min(value = 18, message = "The minimum of age is 18")
    private Integer age;


    private Boolean graduated = false;
}
