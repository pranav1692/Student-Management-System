package com.student_api.student_api.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student_api.student_api.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
     Optional<Student> findByRollNo(int rollNo);
}
