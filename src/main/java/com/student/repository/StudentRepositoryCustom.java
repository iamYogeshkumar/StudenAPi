package com.student.repository;

import java.util.List;

import com.student.entity.Student;

public interface StudentRepositoryCustom {

	List<Student> findStudentCustom();
	 List<Student> findStudentsByDepartment(String departmentName);
}
