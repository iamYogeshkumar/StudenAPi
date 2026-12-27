package com.student.service;

import java.util.List;

import com.student.DTO.CourseRequestDTO;
import com.student.DTO.CourseResponseDTO;

public interface CourseService {

	 CourseResponseDTO createCourse(CourseRequestDTO requestDTO);
	    List<CourseResponseDTO> getAllCourses();
	    CourseResponseDTO getCourseById(Long id);
}
