package com.college.studentService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.studentService.dto.Request;
import com.college.studentService.dto.StudentCourseResponse;
import com.college.studentService.dto.StudentResponse;
import com.college.studentService.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService studentService;
	
	@PostMapping("/newStudent")
	public ResponseEntity<String> createStudent(@RequestBody Request request) {
		 studentService.newStudent(request);
		 return new ResponseEntity<String>("The Student is Registered ", HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public StudentResponse getStudentById(@PathVariable("id") Long studentId) {
		
		System.out.println("Student id is received "+studentId);
		StudentResponse student	=studentService.find(studentId);
		return student;
	}
	
	@GetMapping("/allStudents")
	
	public List<StudentResponse> allStudents(){
		List<StudentResponse> allList=studentService.getAll();
		return allList;
	}
	
	@GetMapping("/callRestApi/{id}")
	public StudentCourseResponse callApi(@PathVariable("id") Long studentId) {
		StudentCourseResponse res=studentService.findStudentWithCourse(studentId);
		return res;
	}
}
