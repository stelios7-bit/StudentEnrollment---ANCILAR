package com.example.Student_courseEnrollment.Repository;

import com.example.Student_courseEnrollment.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {

}
