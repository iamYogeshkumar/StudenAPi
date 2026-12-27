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

import com.student.DTO.DepartmentRequestDto;
import com.student.DTO.DepartmentResponseDto;
import com.student.payload.ApiResponse;
import com.student.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

	private final DepartmentService departmentService;

	@PostMapping
	public ResponseEntity<ApiResponse<DepartmentResponseDto>> createDepartment(
			@Valid @RequestBody DepartmentRequestDto requestDto) {

		System.out.println(">>> CREATE DEPARTMENT CONTROLLER CALLED: " + requestDto.getDepartmentName());

		DepartmentResponseDto response = departmentService.createDepartment(requestDto);

		System.out.println(">>> DEPARTMENT CREATED: " + response.getDepartmentName());

		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.CREATED.value(), "Department created successfully", response));
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<DepartmentResponseDto>>> getAllDepartments() {
		List<DepartmentResponseDto> response = departmentService.getAllDepartments();
		ApiResponse<List<DepartmentResponseDto>> apiResponse = new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.OK.value(), "Departments fetched successfully", response);
		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<DepartmentResponseDto>> getDepartmentById(@PathVariable Long id) {
		DepartmentResponseDto response = departmentService.getDepartmentById(id);
		ApiResponse<DepartmentResponseDto> apiResponse = new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.OK.value(), "Department fetched successfully", response);
		return ResponseEntity.ok(apiResponse);
	}
}
