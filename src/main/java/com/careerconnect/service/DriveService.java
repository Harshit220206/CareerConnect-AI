package com.careerconnect.service;

import com.careerconnect.entity.PlacementDrive;

import java.util.List;
import java.util.Optional;

public interface DriveService {

    PlacementDrive createDrive(PlacementDrive drive);

    Optional<PlacementDrive> getDriveById(String id);

    List<PlacementDrive> getAllDrives();

    PlacementDrive updateDrive(PlacementDrive drive);

    void deleteDrive(String id);

}