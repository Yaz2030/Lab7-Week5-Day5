package com.springbootintuwaiqbootcamp.lab7.Service;

import com.springbootintuwaiqbootcamp.lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getAllCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {
        if (course.getStartDate().isAfter(course.getEndDate())) {
            return false;
        }

        courses.add(course);
        return true;
    }

    public int updateCourse(String courseID, Course course) {
        for (Course oldCourse : courses) {
            if (oldCourse.getCourseID().equalsIgnoreCase(courseID)) {

                if (course.getStartDate().isAfter(course.getEndDate())) {
                    return 2;
                }

                course.setCourseID(oldCourse.getCourseID());
                courses.set(courses.indexOf(oldCourse), course);
                return 1;
            }
        }
        return 3;
    }

    public boolean deleteCourse(String courseID) {
        for (Course course : courses) {
            if (course.getCourseID().equalsIgnoreCase(courseID)) {
                courses.remove(course);
                return true;
            }
        }
        return false;
    }
}