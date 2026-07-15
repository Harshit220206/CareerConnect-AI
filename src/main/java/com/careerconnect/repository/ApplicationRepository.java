package com.careerconnect.repository;

import com.careerconnect.entity.Application;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {

    Application save(Application application);

    Optional<Application> findById(String id);

    List<Application> findAll();

    List<Application> findByStudentId(String studentId);

    List<Application> findByDriveId(String driveId);

    Application update(Application application);

    void deleteById(String id);

}