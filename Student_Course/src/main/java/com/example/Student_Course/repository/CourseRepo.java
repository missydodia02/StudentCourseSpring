package com.example.Student_Course.repository;

import com.example.Student_Course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CourseRepo extends JpaRepository<Course, Long> {

    // 4. Get course with student count
    @Query("SELECT c.name, COUNT(s) FROM Course c LEFT JOIN c.students s GROUP BY c.name")
    List<Object[]> getStudentCountPerCourse();

    // 5. Get courses without any students
    @Query("SELECT c FROM Course c WHERE c.students IS EMPTY")
    List<Course> findCoursesWithoutStudents();

    // 6. Get top N courses by student enrollment
    @Query("SELECT c.name, COUNT(s) as count FROM Course c LEFT JOIN c.students s GROUP BY c.name ORDER BY count DESC")
    List<Object[]> getTopCoursesByEnrollment();
}
