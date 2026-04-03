package com.portal.internshipportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.portal.internshipportal.model.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    // NEW METHOD (ADD THIS)
    List<Company> findByMinCgpaLessThanEqual(double cgpa);
}
