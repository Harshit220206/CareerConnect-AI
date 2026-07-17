package com.careerconnect.repository.impl;

import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.repository.DriveRepository;

import java.util.*;

public class DriveRepositoryImpl implements DriveRepository {

    private static final Map<String, PlacementDrive> driveDatabase = new HashMap<>();

    static {
    PlacementDrive drive = new PlacementDrive();

    drive.setId("DR001");
    drive.setCompanyId("C001");
    drive.setRole("Software Engineer");
    drive.setLocation("Bangalore");
    drive.setPackageOffered(18.5);
    drive.setDeadline(java.time.LocalDate.of(2026, 8, 31));
    drive.setMinimumCgpa(7.5);
    drive.setMaximumBacklogs(0);
    drive.setRequiredSkills(Arrays.asList("Java", "Spring Boot", "SQL"));
    drive.setDriveStatus(com.careerconnect.enums.DriveStatus.OPEN);

    driveDatabase.put(drive.getId(), drive);
    }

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