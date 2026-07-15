package com.careerconnect.service.impl;

import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.repository.DriveRepository;
import com.careerconnect.repository.impl.DriveRepositoryImpl;
import com.careerconnect.service.DriveService;

import java.util.List;
import java.util.Optional;

public class DriveServiceImpl implements DriveService {

    private final DriveRepository repository = new DriveRepositoryImpl();

    @Override
    public PlacementDrive createDrive(PlacementDrive drive) {
        return repository.save(drive);
    }

    @Override
    public Optional<PlacementDrive> getDriveById(String id) {
        return repository.findById(id);
    }

    @Override
    public List<PlacementDrive> getAllDrives() {
        return repository.findAll();
    }

    @Override
    public PlacementDrive updateDrive(PlacementDrive drive) {
        return repository.update(drive);
    }

    @Override
    public void deleteDrive(String id) {
        repository.deleteById(id);
    }
}