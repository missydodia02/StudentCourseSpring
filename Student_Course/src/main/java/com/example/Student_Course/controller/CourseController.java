package com.example.Student_Course.controller;

import com.example.Student_Course.entity.Course;
import com.example.Student_Course.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
	@Autowired
    private CourseService courseService;

    // Create Course
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    // Get all Courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Get student count for each course
    @GetMapping("/student-count")
    public List<Object[]> getStudentCountPerCourse() {
        return courseService.getStudentCountPerCourse();
    }

    // Get courses without students
    @GetMapping("/without-students")
    public List<Course> getCoursesWithoutStudents() {
        return courseService.getCoursesWithoutStudents();
    }

    // Get top courses by enrollment
    @GetMapping("/top")
    public List<Object[]> getTopCoursesByEnrollment() {
        return courseService.getTopCoursesByEnrollment();
    }
}
