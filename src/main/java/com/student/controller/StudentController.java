package com.student.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.DTO.StudentProjectionDTO;
import com.student.DTO.StudentRequestDto;
import com.student.DTO.StudentResponseDto;
import com.student.payload.ApiResponse;
import com.student.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

	private final StudentService studentService;

	@GetMapping
	public ResponseEntity<ApiResponse<List<StudentResponseDto>>> getAllStudents() {
		List<StudentResponseDto> students = studentService.getAllStudents();
		ApiResponse<List<StudentResponseDto>> response = new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.OK.value(), "Student fetched successfully", students);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<StudentResponseDto>> getStudentById(@PathVariable Long id) {
		StudentResponseDto student = studentService.getStudentById(id);
		ApiResponse<StudentResponseDto> response = new ApiResponse<>(true, LocalDateTime.now(), HttpStatus.OK.value(),
				"Student fetched successfully", student);
		return ResponseEntity.ok(response);

	}

	@PostMapping
	public ResponseEntity<ApiResponse<StudentResponseDto>> saveStudent(@Valid @RequestBody StudentRequestDto dto) {
		StudentResponseDto savedStudent = studentService.saveStudent(dto);
		ApiResponse<StudentResponseDto> response = new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.CREATED.value(), "Student created successfully", savedStudent);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		ApiResponse<Object> response = new ApiResponse<>(true, LocalDateTime.now(), HttpStatus.OK.value(),
				"Student deleted successfully", null);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/email/{email}")
	public ResponseEntity<StudentResponseDto> getStudentByEmail(@PathVariable String email) {
		return ResponseEntity.ok(studentService.getStudentByEmail(email));
	}

	// Count students by course
	@GetMapping("/count")
	public ResponseEntity<ApiResponse<Long>> getStudentCountByCourse(@RequestParam String courseName) {
		Long count = studentService.getStudentCountByCourse(courseName);
		return ResponseEntity.ok(new ApiResponse<>(true, LocalDateTime.now(), HttpStatus.OK.value(),
				"Student count fetched successfully", count)

		);
	}

	@DeleteMapping("/email/{email}")
	public ResponseEntity<ApiResponse<String>> deleteStudentByEmail(@PathVariable String email) {
		studentService.deleteStudentByEmail(email);
		return ResponseEntity.ok(
				new ApiResponse<>(true, LocalDateTime.now(), HttpStatus.OK.value(), "Student deleted successfully", null

				));
	}

	// search student by first name and course
	@GetMapping("/search")
	public ResponseEntity<List<StudentResponseDto>> getStudents(@RequestParam String firstName,
			@RequestParam String course) {
		return ResponseEntity.ok(studentService.getStudentByFirstNameAndCourse(firstName, course));
	}

	// search student by first name
	@GetMapping("/search/name")
	public ResponseEntity<List<StudentResponseDto>> getStudentByFirstName(@RequestParam String firstName) {
		return ResponseEntity.ok(studentService.findByFirstNameContaining(firstName));
	}

	// Native query - get student by email
	@GetMapping("/native/email/{email}")
	public ResponseEntity<StudentResponseDto> getStudentByEmailNative(@PathVariable String email) {
		StudentResponseDto response = studentService.getStudentByEmailNative(email);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/sort")
	public ResponseEntity<List<StudentResponseDto>> getSortedStudents() {
		return ResponseEntity.ok(studentService.getAllStudentsSortedByFirstName());
	}

	@GetMapping("/page")
	public ResponseEntity<Page<StudentResponseDto>> getAllStudents(Pageable pageable) {
		return ResponseEntity.ok(studentService.getStudent(pageable));
	}

	// projection DTO
	@GetMapping("/projection/dto")
	public List<StudentProjectionDTO> getStudentProjection() {
		return studentService.getStudentProjection();
	}

	@GetMapping("/search/specification")
	public ResponseEntity<ApiResponse<List<StudentResponseDto>>> searchStudents(
			@RequestParam(required = false) String firstName, @RequestParam(required = false) String email,
			@RequestParam(required = false) String courses) {
		List<StudentResponseDto> students = studentService.searchStudents(firstName, email, courses);
		ApiResponse<List<StudentResponseDto>> response = new ApiResponse<>(true, LocalDateTime.now(),
				HttpStatus.OK.value(), "Student fetched successfully", students);
		return ResponseEntity.ok(response);
	}

	// custom repository
	@GetMapping("/custom")
	public List<StudentResponseDto> getAllStudentCustom() {
		return studentService.getAllStudentCustom();
	}
	
	@GetMapping("/custom/depart")
	public List<StudentResponseDto> getStudentByDepartmentCustom(@RequestParam  String departmentName){
	        return studentService.getStudentByDepartmentCustom(departmentName);
	}
	

}
