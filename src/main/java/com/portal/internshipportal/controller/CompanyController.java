package com.portal.internshipportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.portal.internshipportal.model.Company;
import com.portal.internshipportal.service.CompanyService;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping
    public Company addCompany(@RequestBody Company company) {
        return companyService.saveCompany(company);
    }

    @GetMapping
    public List<Company> getCompanies() {
        return companyService.getAllCompanies();
    }
    @GetMapping("/eligible")
    public List<Company> getEligible(@RequestParam double cgpa) {
        return companyService.getEligibleCompanies(cgpa);
    }
}