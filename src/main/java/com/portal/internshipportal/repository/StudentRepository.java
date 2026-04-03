package com.portal.internshipportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.portal.internshipportal.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}