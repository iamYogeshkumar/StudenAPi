package com.student.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentRequestDto {
	@NotBlank(message = "Department name is required")
	@Size(max = 100, message = "Department name cannot exceed 100 characters")
	private String departmentName;
}
