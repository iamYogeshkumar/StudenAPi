package com.student.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.student.DTO.StudentResponseDto;
import com.student.entity.Address;
import com.student.entity.Course;
import com.student.entity.Department;
import com.student.entity.Student;
import com.student.exception.StudentNotFoundException;
import com.student.repository.CourseRepository;
import com.student.repository.DepartmentRepository;
import com.student.repository.StudentRepository;

import jakarta.transaction.Transactional;


@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class StudentServiceImplIntegrationTest {

	 @Autowired
	    private StudentRepository studentRepository;

	    @Autowired
	    private DepartmentRepository departmentRepository;

	    @Autowired
	    private CourseRepository courseRepository;

	    @Autowired
	    private StudentService studentService;
	    @Test
	    void shouldReturnStudentById(){
	        //Arrange
	        Department department = new Department();
	        department.setDepartmentName("computer science");
	        department = departmentRepository.save(department);

	        Course course  = new Course();
	        course.setCourseName("Spring Boot");
	        course.setDuration("6 Months");
	        course.setFees(25000.0);
	        course.setInstructorName("Ruchi");
	        course = courseRepository.save(course);

	        Address address = new Address();
	        address.setCity("Indore");
	        address.setState("MP");
	        address.setCountry("India");

	        Student student = new Student();
	        student.setFirstName("Pooja");
	        student.setLastName("Rao");
	        student.setEmail("pooja@gmail.com");
	        student.setPassword("Pooja#123");
	        student.setAddress(address);
	        student.setDepartment(department);
	        student.setCourses(List.of(course));
	        Student savedStudent = studentRepository.save(student);

	        //Act
	        StudentResponseDto result = studentService.getStudentById(savedStudent.getId());

	        //Assert

	        assertEquals(savedStudent.getId(),result.getId());
	        assertEquals("Pooja",result.getFirstName());
	        assertEquals("Rao",result.getLastName());
	        assertEquals("pooja@gmail.com",result.getEmail());
	        assertEquals("Indore",result.getAddress().getCity());
	        assertEquals("MP",result.getAddress().getState());
	        assertEquals("India",result.getAddress().getCountry());
	        assertEquals("computer science",result.getDepartmentName());
	        assertEquals(1,result.getCourses().size());
	        assertEquals("Spring Boot",
	                result.getCourses().get(0).getCourseName());

	    }
	    @Test
	    void shouldThrowExceptionWhenStudentNotFound(){
	        assertThrows(
	                StudentNotFoundException.class,()->
	            studentService.getStudentById(999999L)
	        );
	    }
}
