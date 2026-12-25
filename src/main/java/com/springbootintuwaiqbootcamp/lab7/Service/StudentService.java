package com.springbootintuwaiqbootcamp.lab7.Service;

import com.springbootintuwaiqbootcamp.lab7.Model.Student;
import com.springbootintuwaiqbootcamp.lab7.Model.Certificate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final CertificateService certificateService;

    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (student.getGraduated() == null) {
            student.setGraduated(false);
        }
        students.add(student);
    }

    public boolean updateStudent(String studentID, Student student) {
        for (Student oldStudent : students) {
            if (oldStudent.getStudentID().equalsIgnoreCase(studentID)) {
                student.setStudentID(oldStudent.getStudentID());
                student.setGraduated(oldStudent.getGraduated());
                students.set(students.indexOf(oldStudent), student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String studentID) {
        for (Student student : students) {
            if (student.getStudentID().equalsIgnoreCase(studentID)) {
                students.remove(student);
                return true;
            }
        }
        return false;
    }

    // fourth extra endpoint
    public int updateGraduation(String studentID) {

        for (Student student : students) {

            if (student.getStudentID().equalsIgnoreCase(studentID)) {

                for (Certificate certificate : certificateService.getAllCertificates()) {

                    if (certificate.getStudentID().equalsIgnoreCase(studentID)
                            && certificate.getIssued() == true) {

                        student.setGraduated(true);
                        return 1;
                    }
                }

                student.setGraduated(false);
                return 2;
            }
        }

        return 0;
    }
}