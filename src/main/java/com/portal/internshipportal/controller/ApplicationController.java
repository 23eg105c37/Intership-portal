package com.portal.internshipportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.portal.internshipportal.model.Application;
import com.portal.internshipportal.service.ApplicationService;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    // APPLY API
    @PostMapping("/apply")
    public Application apply(@RequestParam Long studentId,
                             @RequestParam Long companyId) {
        return applicationService.apply(studentId, companyId);
    }

    // GET APPLICATIONS BY STUDENT
    @GetMapping("/student/{studentId}")
    public List<Application> getByStudent(@PathVariable Long studentId) {
        return applicationService.getByStudent(studentId);
    }
    @GetMapping("/student/{id}")
    public List<Application> getApplicationsByStudent(@PathVariable Long id) {
        return applicationService.getByStudent(id);
    }
    @GetMapping("/company/{id}")
    public List<Application> getApplicationsByCompany(@PathVariable Long id) {
        return applicationService.getByCompany(id);
    }
    @PutMapping("/{id}/status")
    public Application updateStatus(@PathVariable Long id, @RequestParam String status) {
        return applicationService.updateStatus(id, status);
    }
}