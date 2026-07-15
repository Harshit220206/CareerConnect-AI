package com.careerconnect.service.impl;

import com.careerconnect.entity.Application;
import com.careerconnect.repository.ApplicationRepository;
import com.careerconnect.repository.impl.ApplicationRepositoryImpl;
import com.careerconnect.service.ApplicationService;

import java.util.List;
import java.util.Optional;

public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository repository = new ApplicationRepositoryImpl();

    @Override
    public Application apply(Application application) {
        return repository.save(application);
    }

    @Override
    public Optional<Application> getApplicationById(String id) {
        return repository.findById(id);
    }

    @Override
    public List<Application> getAllApplications() {
        return repository.findAll();
    }

    @Override
    public List<Application> getApplicationsByStudent(String studentId) {
        return repository.findByStudentId(studentId);
    }

    @Override
    public List<Application> getApplicationsByDrive(String driveId) {
        return repository.findByDriveId(driveId);
    }

    @Override
    public Application updateApplication(Application application) {
        return repository.update(application);
    }

    @Override
    public void deleteApplication(String id) {
        repository.deleteById(id);
    }
}