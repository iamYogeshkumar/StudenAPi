package com.student.service;

import java.util.List;

import com.student.DTO.DepartmentRequestDto;
import com.student.DTO.DepartmentResponseDto;

public interface DepartmentService {

	 DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto);
	    List<DepartmentResponseDto> getAllDepartments();
	    DepartmentResponseDto getDepartmentById(Long id);
}
