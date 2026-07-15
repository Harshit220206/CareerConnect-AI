package com.careerconnect.repository.impl;

import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.repository.DriveRepository;

import java.util.*;

public class DriveRepositoryImpl implements DriveRepository {

    private static final Map<String, PlacementDrive> driveDatabase = new HashMap<>();

    @Override
    public PlacementDrive save(PlacementDrive drive) {
        driveDatabase.put(drive.getId(), drive);
        return drive;
    }

    @Override
    public Optional<PlacementDrive> findById(String id) {
        return Optional.ofNullable(driveDatabase.get(id));
    }

    @Override
    public List<PlacementDrive> findAll() {
        return new ArrayList<>(driveDatabase.values());
    }

    @Override
    public PlacementDrive update(PlacementDrive drive) {
        driveDatabase.put(drive.getId(), drive);
        return drive;
    }

    @Override
    public void deleteById(String id) {
        driveDatabase.remove(id);
    }
}