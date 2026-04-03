package com.portal.internshipportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.portal.internshipportal.model.Application;
import com.portal.internshipportal.model.Student;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByStudent(Long studentId);
    List<Application> findByCompanyId(Long companyId);
    
}