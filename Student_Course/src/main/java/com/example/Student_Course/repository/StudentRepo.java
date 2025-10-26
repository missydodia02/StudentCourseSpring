package com.example.Student_Course.repository;

import com.example.Student_Course.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Long> {

    // 1. Get students by course name
    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.name = :courseName")
    List<Student> findByCourseName(String courseName);

    // 2. Get students not enrolled in any course
    @Query("SELECT s FROM Student s WHERE s.courses IS EMPTY")
    List<Student> findStudentsWithoutCourses();

    // 3. Search students by city and course instructor
    @Query("SELECT s FROM Student s JOIN s.courses c WHERE s.city = :city AND c.instructor = :instructor")
    List<Student> searchByCityAndInstructor(String city, String instructor);
}
