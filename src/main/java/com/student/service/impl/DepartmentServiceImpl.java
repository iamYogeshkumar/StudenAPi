package com.student.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.DTO.CourseResponseDTO;
import com.student.DTO.DepartmentRequestDto;
import com.student.DTO.DepartmentResponseDto;
import com.student.DTO.StudentResponseDto;
import com.student.entity.Department;
import com.student.exception.ResourceNotFoundException;
import com.student.repository.DepartmentRepository;
import com.student.service.DepartmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepository departmentRepository;

	@Override
	public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto) {
		Department department = new Department();
		department.setDepartmentName(requestDto.getDepartmentName());
		Department savedDepartment = departmentRepository.save(department);
		return mapToResponseDto(savedDepartment);
	}

	

	@Override
	public List<DepartmentResponseDto> getAllDepartments() {
		 return departmentRepository.findAll()
	                .stream()
	                .map(this:: mapToResponseDto)
	                .toList();
		
	}

	@Override
	public DepartmentResponseDto getDepartmentById(Long id) {
		 Department department = departmentRepository.findById(id)
	                .orElseThrow(()->
	                        new ResourceNotFoundException("Department not found with id: "+id));
	        return mapToResponseDto(department);
	}
	
	 private DepartmentResponseDto mapToResponseDto(Department department){
	        DepartmentResponseDto dto = new DepartmentResponseDto();
	        dto.setId(department.getId());
	        dto.setDepartmentName(department.getDepartmentName());
	        List<StudentResponseDto> students = department.getStudents()
	                .stream()
	                .map(student -> {
	                        StudentResponseDto studentDto = new StudentResponseDto();
	        studentDto.setId(student.getId());
	        studentDto.setFirstName(student.getFirstName());
	        studentDto.setLastName(student.getLastName());
	        studentDto.setEmail(student.getEmail());
	        studentDto.setCourses(student.getCourses()
	                .stream()
	                .map(course->{
	                    CourseResponseDTO courseDto = new CourseResponseDTO();
	                    courseDto.setId(course.getId());
	                    courseDto.setCourseName(course.getCourseName());
	                    return courseDto;
	                }).toList()
	        );
	        return studentDto;
	                })
	                .toList();
	        dto.setStudents(students);
	        return dto;
	    }

}
