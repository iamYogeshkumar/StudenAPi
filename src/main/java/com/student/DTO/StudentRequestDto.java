package com.student.DTO;

import java.util.List;

import com.student.entity.Course;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentRequestDto {
	

	@NotBlank(message = "firstname is required")
	@Size(min = 3,max = 30, message = "firstname must be between 3 to 30 character")
	private String firstName;
	
	@NotBlank(message = "lastName is required")
	@Size(min = 3,max = 30, message = "lastname must be between 3 to 30 character")
	private String lastName;
	
	@Email(message = "Please enter a valid email")
	@NotBlank(message = "email is required")
	private String email;

	
	private String password;
	
	
	private AddressRequestDTO address;
	
	@NotNull(message = " department is required")
	private Long departmentIId;
	
	@NotEmpty(message = "Atleast one course is required")
	List<Long> courseIds ;
	
	
	
	
}
