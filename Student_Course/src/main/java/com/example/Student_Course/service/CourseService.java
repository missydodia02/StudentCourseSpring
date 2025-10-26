package com.example.Student_Course.service;

import com.example.Student_Course.entity.Course;
import com.example.Student_Course.repository.CourseRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
	@Autowired
    private CourseRepo courseRepo;


    public Course createCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public List<Object[]> getStudentCountPerCourse() {
        return courseRepo.getStudentCountPerCourse();
    }

    public List<Course> getCoursesWithoutStudents() {
        return courseRepo.findCoursesWithoutStudents();
    }

    public List<Object[]> getTopCoursesByEnrollment() {
        return courseRepo.getTopCoursesByEnrollment();
    }
}
