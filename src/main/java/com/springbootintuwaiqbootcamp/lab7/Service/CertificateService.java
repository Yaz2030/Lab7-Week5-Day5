package com.springbootintuwaiqbootcamp.lab7.Service;

import com.springbootintuwaiqbootcamp.lab7.Model.Certificate;
import com.springbootintuwaiqbootcamp.lab7.Model.Exam;
import lombok.RequiredArgsConstructor;
import com.springbootintuwaiqbootcamp.lab7.Service.ExamService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CertificateService {
    private final ExamService examService;


    ArrayList<Certificate> certificates = new ArrayList<>();

    public ArrayList<Certificate> getAllCertificates() {
        return certificates;
    }

    public void addCertificate(Certificate certificate) {
        if (certificate.getIssued() == null) {
            certificate.setIssued(false);
        }

        certificates.add(certificate);
    }

    public boolean updateCertificate(String certificateID, Certificate certificate) {
        for (Certificate oldCertificate : certificates) {
            if (oldCertificate.getCertificateID().equalsIgnoreCase(certificateID)) {

                if (certificate.getIssued() == null) {
                    certificate.setIssued(false);
                }

                certificate.setCertificateID(oldCertificate.getCertificateID());
                certificates.set(certificates.indexOf(oldCertificate), certificate);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCertificate(String certificateID) {
        for (Certificate certificate : certificates) {
            if (certificate.getCertificateID().equalsIgnoreCase(certificateID)) {
                certificates.remove(certificate);
                return true;
            }
        }
        return false;
    }


    //third extra endpoint
    public boolean issueCertificate(Certificate certificate) {

        for (Exam exam : examService.getAllExams()) {

            if (exam.getStudentID().equalsIgnoreCase(certificate.getStudentID())
                    && exam.getCourseID().equalsIgnoreCase(certificate.getCourseID())
                    && exam.getPassed() == true) {

                certificate.setIssued(true);
                certificates.add(certificate);
                return true;
            }
        }

        return false;
    }

}