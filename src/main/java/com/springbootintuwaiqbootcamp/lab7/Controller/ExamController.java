package com.springbootintuwaiqbootcamp.lab7.Controller;

import com.springbootintuwaiqbootcamp.lab7.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.lab7.Model.Exam;
import com.springbootintuwaiqbootcamp.lab7.Service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/exam")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllExams() {
        return ResponseEntity.status(200).body(examService.getAllExams());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addExam(@RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        examService.addExam(exam);
        return ResponseEntity.status(201).body(new ApiResponse("Exam added successfully"));
    }

    @PutMapping("/update/{examID}")
    public ResponseEntity<?> updateExam(@PathVariable String examID, @RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (examService.updateExam(examID, exam)) {
            return ResponseEntity.status(200).body(new ApiResponse("Exam updated successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Exam not found"));
    }

    @DeleteMapping("/delete/{examID}")
    public ResponseEntity<?> deleteExam(@PathVariable String examID) {
        if (!examService.deleteExam(examID)) {
            return ResponseEntity.status(404).body(new ApiResponse("Exam not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Exam deleted successfully"));
    }


    //first extra endpoint
    @GetMapping("/exams-by-student/{studentID}")
    public ResponseEntity<?> getExamsByStudentID(@PathVariable String studentID) {

        ArrayList<Exam> studentExams = examService.getExamsByStudentID(studentID);

        if (studentExams.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Exams' student not found"));
        }
        return ResponseEntity.status(200).body(studentExams);
    }


    //second
    @GetMapping("/exams-by-course/{courseID}")
    public ResponseEntity<?> getExamsByCourseID(@PathVariable String courseID) {

        ArrayList<Exam> courseExams = examService.getExamsByCourseID(courseID);

        return ResponseEntity.status(200).body(courseExams);
    }
}