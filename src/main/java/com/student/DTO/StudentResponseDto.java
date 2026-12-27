package com.student.DTO;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class StudentResponseDto {

	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String departmentName;
	private AddressResponseDTO address;
	private List<CourseResponseDTO> courses;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private String createdBy;
	private String lastModifiedBy;
}
