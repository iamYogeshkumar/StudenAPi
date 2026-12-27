package com.student.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.DTO.CourseRequestDTO;
import com.student.DTO.CourseResponseDTO;
import com.student.payload.ApiResponse;
import com.student.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

	private final CourseService courseService;
	
	  @PostMapping
	    public ResponseEntity<ApiResponse<CourseResponseDTO>> createCourse(@Valid @RequestBody
	                                                                       CourseRequestDTO dto){
	        CourseResponseDTO response = courseService.createCourse(dto);
	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body(new ApiResponse<>(
	                        true,
	                        LocalDateTime.now(),
	                        HttpStatus.CREATED.value(),
	                        "Course created successfully",
	                        response
	                ));

	    }
	  
	  @GetMapping
	    public ResponseEntity<ApiResponse<List<CourseResponseDTO>>> getAllCourses(){
	        return ResponseEntity.ok(
	                new ApiResponse<>(
	                        true,
	                        LocalDateTime.now(),
	                        HttpStatus.OK.value(),
	                        "All courses fetched successfully",
	                        courseService.getAllCourses()

	                )
	        );
	    }
	  
	  @GetMapping("/{id}")
	    public ResponseEntity<ApiResponse<CourseResponseDTO>>getCourseById(@PathVariable Long id){

	        return ResponseEntity.ok(
	                new ApiResponse<>(
	                        true,
	                        LocalDateTime.now(),
	                        HttpStatus.OK.value(),
	                        "Course fetched successfully",
	                        courseService.getCourseById(id)
	                )
	        );
	    }
	
	
	
	
	
}
