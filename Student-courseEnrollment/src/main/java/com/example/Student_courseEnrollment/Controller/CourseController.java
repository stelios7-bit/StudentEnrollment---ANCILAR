package com.example.Student_courseEnrollment.Controller;

import com.example.Student_courseEnrollment.Entity.Course;
import com.example.Student_courseEnrollment.Entity.Student;
import com.example.Student_courseEnrollment.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        course.setEnrolledCount(0);
        return courseRepository.save(course);
    }
    @GetMapping("/{id}/students")
    public List<Student> getStudentsByCourse(@PathVariable Long id) {
        Course course = courseRepository.findById(String.valueOf(id))
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return new ArrayList<>(course.getStudents());
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
}
