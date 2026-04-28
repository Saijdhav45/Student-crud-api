package com.college.studentService.dto;

import java.math.BigDecimal;

public class CourseResponse {
	
	private Long courseId;
	private String courseName;
	private String courseDuration;
	private BigDecimal courseFee;
	
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCourseDuration() {
		return courseDuration;
	}
	public void setCourseDuration(String courseDuration) {
		this.courseDuration = courseDuration;
	}
	public BigDecimal getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(BigDecimal courseFee) {
		this.courseFee = courseFee;
	}
	
	
}
