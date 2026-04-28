package com.college.studentService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.studentService.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
