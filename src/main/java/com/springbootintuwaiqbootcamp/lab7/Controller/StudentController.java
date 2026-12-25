package com.springbootintuwaiqbootcamp.lab7.Controller;

import com.springbootintuwaiqbootcamp.lab7.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.lab7.Model.Student;
import com.springbootintuwaiqbootcamp.lab7.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        studentService.addStudent(student);
        return ResponseEntity.status(201).body(new ApiResponse("Student added successfully"));
    }

    @PutMapping("/update/{studentID}")
    public ResponseEntity<?> updateStudent(@PathVariable String studentID, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (studentService.updateStudent(studentID, student)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }

    @DeleteMapping("/delete/{studentID}")
    public ResponseEntity<?> deleteStudent(@PathVariable String studentID) {
        if (!studentService.deleteStudent(studentID)) {
            return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }


    // fourth extra endpoint
    @PutMapping("/change-graduation/{studentID}")
    public ResponseEntity<?> updateGraduation(@PathVariable String studentID) {

        int result = studentService.updateGraduation(studentID);

        if (result == 1) {
            return ResponseEntity.status(200).body(new ApiResponse("Student graduated successfully"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Certificate has not been issued"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }
}