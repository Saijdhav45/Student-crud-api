package com.college.studentService.dto;

public class StudentCourseResponse {
	private Long studentId;
	private String studentName;
	private String emailId;
	private CourseResponse course;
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
	public CourseResponse getCourse() {
		return course;
	}
	public void setCourse(CourseResponse course) {
		this.course = course;
	}
	
	
}
