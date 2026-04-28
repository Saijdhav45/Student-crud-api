package com.college.studentService.dto;

public class StudentResponse {
	private Long studentId;
	private String studentName;
	private String emailId;
	private Long courseId;
	public StudentResponse(Long studentId, String studentName, String emailId, Long courseId) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.emailId = emailId;
		this.courseId = courseId;
	}
	
	
	
	public StudentResponse() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	
	
}
