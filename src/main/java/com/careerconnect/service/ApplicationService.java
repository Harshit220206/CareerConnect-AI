package com.careerconnect.service;

import com.careerconnect.entity.Application;

import java.util.List;
import java.util.Optional;

public interface ApplicationService {

    Application apply(Application application);

    Optional<Application> getApplicationById(String id);

    List<Application> getAllApplications();

    List<Application> getApplicationsByStudent(String studentId);

    List<Application> getApplicationsByDrive(String driveId);

    Application updateApplication(Application application);

    void deleteApplication(String id);

}