package com.portal.internshipportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portal.internshipportal.model.Application;
import com.portal.internshipportal.model.Student;
import com.portal.internshipportal.model.Company;
import com.portal.internshipportal.repository.ApplicationRepository;
import com.portal.internshipportal.repository.StudentRepository;
import com.portal.internshipportal.repository.CompanyRepository;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    // APPLY FOR COMPANY
    public Application apply(Long studentId, Long companyId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Application app = new Application();
        app.setStudent(student);
        app.setCompany(company);

        // CGPA check
        if (student.getCgpa() >= company.getMinCgpa()) {
            app.setStatus("APPLIED");
        } else {
            app.setStatus("REJECTED");
        }

        return applicationRepository.save(app);
    }

    // GET APPLICATIONS BY STUDENT
    public List<Application> getByStudent(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return applicationRepository.findByStudent(studentId);
    }
    public List<Application> getByCompany(Long companyId) {
        return applicationRepository.findByCompanyId(companyId);
    }
    public Application updateStatus(Long applicationId, String status) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);
        return applicationRepository.save(app);
    }
}