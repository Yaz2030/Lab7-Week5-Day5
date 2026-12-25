package com.springbootintuwaiqbootcamp.lab7.Controller;

import com.springbootintuwaiqbootcamp.lab7.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.lab7.Model.Course;
import com.springbootintuwaiqbootcamp.lab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (!courseService.addCourse(course)) {
            return ResponseEntity.status(400).body(new ApiResponse("Start date must be before or equal to end date"));
        }

        return ResponseEntity.status(201).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{courseID}")
    public ResponseEntity<?> updateCourse(@PathVariable String courseID, @RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int result = courseService.updateCourse(courseID, course);

        if (result == 1) {
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        } else if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Start date must be before or equal to end date"));
        } else {
            return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
        }
    }

    @DeleteMapping("/delete/{courseID}")
    public ResponseEntity<?> deleteCourse(@PathVariable String courseID) {
        if (!courseService.deleteCourse(courseID)) {
            return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }
}