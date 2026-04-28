package com.college.studentService.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.college.studentService.dto.CourseResponse;
import com.college.studentService.dto.Request;
import com.college.studentService.dto.StudentCourseResponse;
import com.college.studentService.dto.StudentResponse;
import com.college.studentService.entity.Student;
import com.college.studentService.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository studentRepository;
	
	@Autowired
	RestTemplate restTemplate;

	public String newStudent(Request request) {
		Student student=new Student();
		student.setStudentId(request.getStudentId());
		student.setStudentName(request.getStudentName());
		student.setStudentEmail(request.getEmailId());
		student.setCourseId(request.getCourseId());
		studentRepository.save(student);
		
		return "Student Registerd Successfully ";
		
	}

	public StudentResponse find(Long studentId) {

		Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
		
		StudentResponse response=new StudentResponse();
		 response.setStudentId(student.getStudentId());
		response.setStudentName(student.getStudentName());
		response.setEmailId(student.getStudentEmail());
		response.setCourseId(student.getCourseId());
		
		return response;
	
		
	}

	public List<StudentResponse> getAll() {
		List<Student> all=studentRepository.findAll();
		
		List<StudentResponse> studentsList=all.stream().map(v-> new  StudentResponse(v.getStudentId(),v.getStudentName(),v.getStudentEmail(),v.getCourseId()) {
		
	}).collect(Collectors.toList());
	
		return studentsList;
	
	}
	
	
	  // INTEGRATION METHOD (STUDENT + COURSE DETAILS)
	
    public StudentCourseResponse findStudentWithCourse(Long studentId) {

        // Step 1: Fetch student from DB
        Student student = studentRepository
                .findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Long courseId = student.getCourseId();

        // Step 2: Call Course Service API
        CourseResponse course =
                restTemplate.getForObject(
                        "http://localhost:8084/api/courses/" + courseId,
                        CourseResponse.class
                );
        
        // 3 : Call course api using the webClient 
        
      /*  CourseResponse course =
                webClient
                        .get()
                        .uri("http://localhost:8084/api/courses/" + courseId)
                        .retrieve()
                        .bodyToMono(CourseResponse.class)
                        .block(); */
        
        
        // Step 4: Build final response
        StudentCourseResponse response = new StudentCourseResponse();

        response.setStudentId(student.getStudentId());
        response.setStudentName(student.getStudentName());
        response.setEmailId(student.getStudentEmail());
        response.setCourse(course);

        return response;
    }
}
