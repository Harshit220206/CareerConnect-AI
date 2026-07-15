package com.careerconnect.controller;

import com.careerconnect.entity.Application;
import com.careerconnect.service.ApplicationService;
import com.careerconnect.service.impl.ApplicationServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService = new ApplicationServiceImpl();

    @PostMapping
    public Application apply(@RequestBody Application application) {
        return applicationService.apply(application);
    }

    @GetMapping("/{id}")
    public Optional<Application> getApplicationById(@PathVariable String id) {
        return applicationService.getApplicationById(id);
    }

    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/student/{studentId}")
    public List<Application> getApplicationsByStudent(@PathVariable String studentId) {
        return applicationService.getApplicationsByStudent(studentId);
    }

    @GetMapping("/drive/{driveId}")
    public List<Application> getApplicationsByDrive(@PathVariable String driveId) {
        return applicationService.getApplicationsByDrive(driveId);
    }

    @PutMapping
    public Application updateApplication(@RequestBody Application application) {
        return applicationService.updateApplication(application);
    }

    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable String id) {
        applicationService.deleteApplication(id);
        return "Application Deleted Successfully";
    }
}