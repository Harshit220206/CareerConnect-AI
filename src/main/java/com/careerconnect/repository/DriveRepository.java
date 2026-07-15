package com.careerconnect.repository;

import com.careerconnect.entity.PlacementDrive;

import java.util.List;
import java.util.Optional;

public interface DriveRepository {

    PlacementDrive save(PlacementDrive drive);

    Optional<PlacementDrive> findById(String id);

    List<PlacementDrive> findAll();

    PlacementDrive update(PlacementDrive drive);

    void deleteById(String id);

}