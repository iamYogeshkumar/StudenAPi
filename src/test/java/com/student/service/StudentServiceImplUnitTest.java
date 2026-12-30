package com.student.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.student.DTO.StudentResponseDto;
import com.student.entity.Address;
import com.student.entity.Department;
import com.student.entity.Student;
import com.student.exception.StudentNotFoundException;
import com.student.repository.StudentRepository;
import com.student.service.impl.StudentServiceImpl;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplUnitTest {

	@Mock
	private StudentRepository studentRepository;

	@InjectMocks
	private StudentServiceImpl studentService;

	@Test
	void shouldReturnStudentById() {
		// Arrange
		Student student = new Student();
		student.setId(1L);
		student.setFirstName("Usha");
		student.setLastName("yadav");
		student.setEmail("usha@gmail.com");

		Address address = new Address();
		address.setCity("udaipur");
		address.setState("Rajasthan");
		address.setCountry("India");
		student.setAddress(address);

		Department department = new Department();
		department.setDepartmentName("cs");
		student.setDepartment(department);
		student.setCourses(List.of());

		when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

		// Act
		StudentResponseDto result = studentService.getStudentById(1L);

		// Assert
		assertEquals(1L, result.getId());
		assertEquals("Usha", result.getFirstName());
		assertEquals("yadav", result.getLastName());
		assertEquals("usha@gmail.com", result.getEmail());
		verify(studentRepository, times(1)).findById(1L);
		//
//	        verify(studentRepository,never()).deleteById(1L);
	}

	@Test
	void shouldThrowExceptionWhenRepositoryFails() {
		// Arrange
		when(studentRepository.findById(1L)).thenThrow(new RuntimeException());

		// Act
		RuntimeException exception = assertThrows(RuntimeException.class, () -> studentService.getStudentById(1L)

		);
	}
	
	  @Test
	    void shouldThrowExceptionWhenStudentNotFound(){

	        //Arrange
	        when(studentRepository.findById(99L)).thenReturn(Optional.empty());
	        //Act & Assert
	        assertThrows(
	                StudentNotFoundException.class,()->
	                        studentService.getStudentById(99L)
	        );
	    }
	
	
}
