package com.springbootintuwaiqbootcamp.lab7.Service;

import com.springbootintuwaiqbootcamp.lab7.Model.Exam;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ExamService {

    ArrayList<Exam> exams = new ArrayList<>();

    public ArrayList<Exam> getAllExams() {
        return exams;
    }

    public void addExam(Exam exam) {
        if (exam.getPassed() == null) {
            exam.setPassed(false);
        }

        exams.add(exam);
    }

    public boolean updateExam(String examID, Exam exam) {
        for (Exam oldExam : exams) {
            if (oldExam.getExamID().equalsIgnoreCase(examID)) {

                if (exam.getPassed() == null) {
                    exam.setPassed(false);
                }

                exam.setExamID(oldExam.getExamID());
                exams.set(exams.indexOf(oldExam), exam);
                return true;
            }
        }
        return false;
    }

    public boolean deleteExam(String examID) {
        for (Exam exam : exams) {
            if (exam.getExamID().equalsIgnoreCase(examID)) {
                exams.remove(exam);
                return true;
            }
        }
        return false;
    }



    //first extra endpoint
    public ArrayList<Exam> getExamsByStudentID(String studentID) {

        ArrayList<Exam> studentExams = new ArrayList<>();

        for (Exam exam : exams) {
            if (exam.getStudentID().equalsIgnoreCase(studentID)) {
                studentExams.add(exam);
            }
        }

        return studentExams;
    }


    // second extra endpoint
    public ArrayList<Exam> getExamsByCourseID(String courseID) {

        ArrayList<Exam> courseExams = new ArrayList<>();

        for (Exam exam : exams) {
            if (exam.getCourseID().equalsIgnoreCase(courseID)) {
                courseExams.add(exam);
            }
        }

        return courseExams;
    }
}