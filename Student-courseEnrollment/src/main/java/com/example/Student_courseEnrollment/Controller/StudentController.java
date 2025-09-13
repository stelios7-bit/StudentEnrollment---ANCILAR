package com.example.Student_courseEnrollment.Controller;

import com.example.Student_courseEnrollment.Entity.Course;
import com.example.Student_courseEnrollment.Entity.Student;
import com.example.Student_courseEnrollment.Repository.CourseRepository;
import com.example.Student_courseEnrollment.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

        @Autowired
        private StudentRepository studentRepository;
        @Autowired
        private CourseRepository courseRepository;


        @PostMapping
        public Student createStudent(@RequestBody Student student) {
                return studentRepository.save(student);
        }

        @GetMapping("/{id}/courses")
        public List<Course> getCoursesByStudent(@PathVariable Long id) {
                Student student = studentRepository.findById(String.valueOf(id))
                        .orElseThrow(() -> new RuntimeException("Student not found"));
                return new ArrayList<>(student.getCourses());
        }

        @PostMapping("/enroll")
        public String enrollStudent(@RequestParam Long studentId, @RequestParam Long courseId) {
                Student student = studentRepository.findById(String.valueOf(studentId))
                        .orElseThrow(() -> new RuntimeException("Student not found"));
                Course course = courseRepository.findById(String.valueOf(courseId))
                        .orElseThrow(() -> new RuntimeException("Course not found"));

                if (course.getEnrolledCount() >= course.getCapacity()) {
                        return "Enrollment failed: Course is full!";
                }

                if (student.getCourses().contains(course)) {
                        return "Enrollment failed: Student already enrolled!";
                }

                student.getCourses().add(course);
                course.getStudents().add(student);
                course.setEnrolledCount(course.getEnrolledCount() + 1);

                studentRepository.save(student);
                courseRepository.save(course);

                return "Student enrolled successfully!";
        }

        @DeleteMapping("/unenroll")
        public String unenrollStudent(@RequestParam Long studentId, @RequestParam Long courseId) {
                Student student = studentRepository.findById(String.valueOf(studentId))
                        .orElseThrow(() -> new RuntimeException("Student not found"));
                Course course = courseRepository.findById(String.valueOf(courseId))
                        .orElseThrow(() -> new RuntimeException("Course not found"));

                if (!student.getCourses().contains(course)) {
                        return "Unenroll failed: Student not enrolled in this course!";
                }

                student.getCourses().remove(course);
                course.getStudents().remove(student);
                course.setEnrolledCount(course.getEnrolledCount() - 1);

                studentRepository.save(student);
                courseRepository.save(course);

                return "Student unenrolled successfully!";
        }
}
