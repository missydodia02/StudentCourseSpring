package com.example.Student_Course.controller;

import com.example.Student_Course.entity.Student;
import com.example.Student_Course.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
    private StudentService studentService;

   
    // Create Student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get students by course name
    @GetMapping("/by-course/{courseName}")
    public List<Student> getStudentsByCourse(@PathVariable String courseName) {
        return studentService.getStudentsByCourseName(courseName);
    }

    // Get students without any course
    @GetMapping("/without-course")
    public List<Student> getStudentsWithoutCourses() {
        return studentService.getStudentsWithoutCourses();
    }

    // Search by city and instructor
    @GetMapping("/search")
    public List<Student> searchByCityAndInstructor(@RequestParam String city, @RequestParam String instructor) {
        return studentService.searchByCityAndInstructor(city, instructor);
    }
}
