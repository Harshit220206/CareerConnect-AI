package com.careerconnect.repository.impl;

import com.careerconnect.entity.Application;
import com.careerconnect.repository.ApplicationRepository;

import java.util.*;

public class ApplicationRepositoryImpl implements ApplicationRepository {

    private static final Map<String, Application> applicationDatabase = new HashMap<>();

    @Override
    public Application save(Application application) {
        applicationDatabase.put(application.getId(), application);
        return application;
    }

    @Override
    public Optional<Application> findById(String id) {
        return Optional.ofNullable(applicationDatabase.get(id));
    }

    @Override
    public List<Application> findAll() {
        return new ArrayList<>(applicationDatabase.values());
    }

    @Override
    public List<Application> findByStudentId(String studentId) {

        List<Application> result = new ArrayList<>();

        for (Application application : applicationDatabase.values()) {

            if (application.getStudentId() != null &&
                    application.getStudentId().equals(studentId)) {

                result.add(application);
            }
        }

        return result;
    }

    @Override
    public List<Application> findByDriveId(String driveId) {

        List<Application> result = new ArrayList<>();

        for (Application application : applicationDatabase.values()) {

            if (application.getDriveId() != null &&
                    application.getDriveId().equals(driveId)) {

                result.add(application);
            }
        }

        return result;
    }

    @Override
    public Application update(Application application) {
        applicationDatabase.put(application.getId(), application);
        return application;
    }

    @Override
    public void deleteById(String id) {
        applicationDatabase.remove(id);
    }
}