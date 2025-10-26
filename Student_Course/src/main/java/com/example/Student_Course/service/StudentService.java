package com.example.Student_Course.service;

import com.example.Student_Course.entity.Student;
import com.example.Student_Course.repository.StudentRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
	@Autowired //otherwise nullpointer exception
    private  StudentRepo studentRepo;

    public Student createStudent(Student student) {
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public List<Student> getStudentsByCourseName(String courseName) {
        return studentRepo.findByCourseName(courseName);
    }

    public List<Student> getStudentsWithoutCourses() {
        return studentRepo.findStudentsWithoutCourses();
    }

    public List<Student> searchByCityAndInstructor(String city, String instructor) {
        return studentRepo.searchByCityAndInstructor(city, instructor);
    }
}
