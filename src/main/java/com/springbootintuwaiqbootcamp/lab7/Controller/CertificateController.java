package com.springbootintuwaiqbootcamp.lab7.Controller;

import com.springbootintuwaiqbootcamp.lab7.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.lab7.Model.Certificate;
import com.springbootintuwaiqbootcamp.lab7.Service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/certificate")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCertificates() {
        return ResponseEntity.status(200).body(certificateService.getAllCertificates());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCertificate(@RequestBody @Valid Certificate certificate, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        certificateService.addCertificate(certificate);
        return ResponseEntity.status(201).body(new ApiResponse("Certificate added successfully"));
    }

    @PutMapping("/update/{certificateID}")
    public ResponseEntity<?> updateCertificate(@PathVariable String certificateID, @RequestBody @Valid Certificate certificate, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (certificateService.updateCertificate(certificateID, certificate)) {
            return ResponseEntity.status(200).body(new ApiResponse("Certificate updated successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Certificate not found"));
    }

    @DeleteMapping("/delete/{certificateID}")
    public ResponseEntity<?> deleteCertificate(@PathVariable String certificateID) {
        if (!certificateService.deleteCertificate(certificateID)) {
            return ResponseEntity.status(404).body(new ApiResponse("Certificate not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Certificate deleted successfully"));
    }


    //third extra endpoint
    @PostMapping("/issue/{studentID}/{courseID}")
    public ResponseEntity<?> issueCertificate(
            @PathVariable String studentID,
            @PathVariable String courseID,
            @RequestBody Certificate certificate) {

        certificate.setStudentID(studentID);
        certificate.setCourseID(courseID);

        if (certificateService.issueCertificate(certificate)) {
            return ResponseEntity.status(201)
                    .body(new ApiResponse("Certificate issued successfully"));
        }

        return ResponseEntity.status(400)
                .body(new ApiResponse("Student has not passed the exam"));
    }
}