package com.student.repository;

import java.util.List;

import com.student.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

public class StudentRepositoryCustomImpl  implements StudentRepositoryCustom{
	
	 @PersistenceContext
	  private EntityManager entityManager;

	@Override
	public List<Student> findStudentCustom() {
		TypedQuery<Student> query = entityManager.createQuery(" SELECT s FROM Student s",Student.class);
		return query.getResultList();
	}

	@Override
	public List<Student> findStudentsByDepartment(String departmentName) {
		TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student where s.department.departmentName= :departmentName",Student.class);
		 query.setParameter("departmentName",departmentName);
		return query.getResultList();
	}

}
