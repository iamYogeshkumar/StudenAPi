package com.student.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.student.DTO.AddressResponseDTO;
import com.student.DTO.CourseResponseDTO;
import com.student.DTO.StudentProjectionDTO;
import com.student.DTO.StudentRequestDto;
import com.student.DTO.StudentResponseDto;
import com.student.entity.Address;
import com.student.entity.Course;
import com.student.entity.Department;
import com.student.entity.Student;
import com.student.exception.DuplicateEmailException;
import com.student.exception.ResourceNotFoundException;
import com.student.exception.StudentNotFoundException;
import com.student.repository.CourseRepository;
import com.student.repository.DepartmentRepository;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;
import com.student.specification.StudentSpecification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	private final DepartmentRepository departmentRepository;
	private final CourseRepository courseRepository;

	@Override
	public StudentResponseDto saveStudent(StudentRequestDto dto) {

		if (studentRepository.existsByEmail(dto.getEmail())) {
			throw new RuntimeException("Student already exist with email : " + dto.getEmail());
		}
		// Address entity
		Address address = new Address();
		address.setCity(dto.getAddress().getCity());
		address.setState(dto.getAddress().getState());
		address.setCountry(dto.getAddress().getCountry());

		Department department = departmentRepository.findById(dto.getDepartmentIId()).orElseThrow(
				() -> new ResourceNotFoundException("Department not found with id :" + dto.getDepartmentIId()));

		// course entity
		List<Course> courses = courseRepository.findAllById(dto.getCourseIds());

		Student student = new Student();
		student.setFirstName(dto.getFirstName());
		student.setLastName(dto.getLastName());
		student.setEmail(dto.getEmail());
		student.setPassword(dto.getPassword());
		student.setDepartment(department);
		student.setCourses(courses);
		student.setAddress(address);
		Student savedStudent = studentRepository.save(student);
		return mapToResponseDto(savedStudent);

	}

	@Override
	public List<StudentResponseDto> getAllStudents() {
		log.info("Student fetching");
		List<Student> all = studentRepository.findAll();
		List<StudentResponseDto> list = all.stream().map(this::mapToResponseDto).toList();
		log.info("sucessfully fetch Students {}",list.size());
		return list;
	}

	@Override
	public StudentResponseDto getStudentById(Long id) {
		log.debug("Fetching student with id: {} ",id);
		Student student = studentRepository.findById(id)
				.orElseThrow(() ->{ log.warn("Student not found with id: {}",id) ;
					return new StudentNotFoundException("Student not found by id " + id);});
		log.info("student fetch successfully with id {} ",id);
		return mapToResponseDto(student);
	}

	@Override
	public void deleteStudent(Long id) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student not found by id " + id));
		student.setDeleted(true);
		studentRepository.save(student);
	}
	
	@Override
	public void deleteStudentByEmail(String email) {
		Student student = studentRepository.findByEmail(email)
				.orElseThrow(() -> new StudentNotFoundException("Student not found with email: " + email));
		student.setDeleted(true);
		studentRepository.save(student);

	}

	@Override
	public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student not found by id " + id));

		if (studentRepository.existsByEmail(dto.getEmail()) && !existingStudent.getEmail().equals(dto.getEmail())) {
			throw new DuplicateEmailException("Student already exists with email: " + dto.getEmail());
		}

		existingStudent.setFirstName(dto.getFirstName());
		existingStudent.setLastName(dto.getLastName());
		existingStudent.setEmail(dto.getEmail());

		if (dto.getAddress() != null) {
			Address address = existingStudent.getAddress();
			if (existingStudent.getAddress() == null) {
				address = new Address();
			}
			address.setCity(dto.getAddress().getCity());
			address.setState(dto.getAddress().getState());
			address.setCountry(dto.getAddress().getCountry());
			existingStudent.setAddress(address);
		}

		Department department = departmentRepository.findById(dto.getDepartmentIId())
				.orElseThrow(() -> new ResourceNotFoundException(
						"Department not found with department id: " + dto.getDepartmentIId()));

		existingStudent.setDepartment(department);
	
		List<Course> courses = courseRepository.findAllById(dto.getCourseIds());
		existingStudent.setCourses(courses);
		
		Student updateStudent = studentRepository.save(existingStudent);

		return mapToResponseDto(updateStudent);
	}

	@Override
	public StudentResponseDto patchStudent(Long id, StudentRequestDto dto) {

		return null;
	}

	@Override
	public StudentResponseDto getStudentByEmail(String email) {
		Student student = studentRepository.findByEmail(email)
				.orElseThrow(() -> new StudentNotFoundException("Student not found by email " + email));
		return mapToResponseDto(student);

	}

	@Override
	public Long getStudentCountByCourse(String courseName) {
		return studentRepository.countStudentByCourse(courseName);

	}

	

	@Override
	public List<StudentResponseDto> getStudentByFirstNameAndCourse(String firstName, String course) {
		List<Student> list = studentRepository.findByFirstNameAndCourse(firstName, course);
		 return list.stream().map(this::mapToResponseDto).toList();
		
	}

	@Override
	public List<StudentResponseDto> findByFirstNameContaining(String keyword) {
		List<Student> list = studentRepository.findByFirstNameContaining(keyword);
		List<StudentResponseDto> studentDto = list.stream().map(this::mapToResponseDto).toList();
		return studentDto;
	}

	@Override
	public StudentResponseDto getStudentByEmailNative(String email) {
		Student student = studentRepository.findStudentByEmailNative(email).orElseThrow(()-> new StudentNotFoundException("Student not sound with email : "+email));
		return mapToResponseDto(student);
	}

	@Override
	public List<StudentResponseDto> getAllStudentsSortedByFirstName() {
		List<Student> students = studentRepository.findAll(
				 Sort.by("firstName").descending());
		
				
		return students.stream().map(this::mapToResponseDto).toList();
	}

	@Override
	public Page<StudentResponseDto> getStudent(Pageable pageable) {
		 Page<Student> studentPage = studentRepository.findAll(pageable);
		return  studentPage.map(this::mapToResponseDto);
	}

	@Override
	public List<StudentProjectionDTO> getStudentProjection() {
		
		return studentRepository.getStudentProjection();

	}

	@Override
	public List<StudentResponseDto> searchStudents(String firstName, String email, String courses) {
		 Specification<Student> specification = Specification.allOf(
	                StudentSpecification.hasFirstName(firstName),
	               StudentSpecification.hasEmail(email),
	               StudentSpecification.hasCourses(courses));
	        List<Student> students = studentRepository.findAll(specification);
	        return students.stream()
	                .map(this::mapToResponseDto).toList();
		
	}

	@Override
	public List<StudentResponseDto> getAllStudentCustom() {
		 List<Student> students = studentRepository.findStudentCustom();
	        return students.stream()
	                .map(this::mapToResponseDto)
	                .toList();
	}

	@Override
	public List<StudentResponseDto> getStudentByDepartmentCustom(String departmentName) {
		 List<Student> students = studentRepository.findStudentsByDepartment(departmentName);
	        return students.stream()
	                .map(this::mapToResponseDto)
	                .toList();
		
	}

	private StudentResponseDto mapToResponseDto(Student student) {
		StudentResponseDto dto = new StudentResponseDto();
		dto.setFirstName(student.getFirstName());
		dto.setLastName(student.getLastName());
		dto.setEmail(student.getEmail());
		dto.setId(student.getId());

		if (student.getAddress() != null) {
			AddressResponseDTO addressDto = new AddressResponseDTO();
			addressDto.setCity(student.getAddress().getCity());
			addressDto.setState(student.getAddress().getState());
			addressDto.setCountry(student.getAddress().getCountry());
			dto.setAddress(addressDto);
		} else {
			dto.setAddress(null);
		}

		if (student.getDepartment() != null) {
			dto.setDepartmentName(student.getDepartment().getDepartmentName());
		} else {
			dto.setDepartmentName(null);
		}

		if (student.getCourses() != null) {
			dto.setCourses(student.getCourses().stream().map(course -> new CourseResponseDTO(course.getId(),
					course.getCourseName(), course.getDuration(), course.getFees(), course.getInstructorName()))
					.toList());
		} else {
			dto.setCourses(List.of());
		}

		return dto;
	}

}
