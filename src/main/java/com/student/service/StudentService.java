package com.student.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.student.DTO.StudentProjectionDTO;
import com.student.DTO.StudentRequestDto;
import com.student.DTO.StudentResponseDto;

public interface StudentService {

	  StudentResponseDto saveStudent(StudentRequestDto dto);
	    List<StudentResponseDto> getAllStudents();
	    StudentResponseDto getStudentById(Long id);
	    void deleteStudent(Long id);
	    StudentResponseDto updateStudent(Long id,StudentRequestDto dto);
	    StudentResponseDto patchStudent(Long id,StudentRequestDto dto);
	    StudentResponseDto getStudentByEmail(String email);
	    Long getStudentCountByCourse(String courseName);
	    void deleteStudentByEmail(String email);
	    List<StudentResponseDto> getStudentByFirstNameAndCourse(String firstName,String course);
	    List<StudentResponseDto> findByFirstNameContaining(String keyword);
	    StudentResponseDto getStudentByEmailNative(String email);
	    List<StudentResponseDto> getAllStudentsSortedByFirstName();
	    Page<StudentResponseDto> getStudent(Pageable pageable);
	    List<StudentProjectionDTO> getStudentProjection();
	    List<StudentResponseDto> searchStudents(String firstName,String email,String courses);
	    List<StudentResponseDto> getAllStudentCustom();
	    List<StudentResponseDto> getStudentByDepartmentCustom(String  departmentName);
}
