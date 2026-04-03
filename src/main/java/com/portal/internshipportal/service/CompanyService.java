package com.portal.internshipportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portal.internshipportal.model.Company;
import com.portal.internshipportal.repository.CompanyRepository;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public Company saveCompany(Company company) {
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
    public List<Company> getEligibleCompanies(double cgpa) {
        return companyRepository.findByMinCgpaLessThanEqual(cgpa);
    }
}

