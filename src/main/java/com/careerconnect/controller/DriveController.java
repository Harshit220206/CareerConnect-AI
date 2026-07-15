package com.careerconnect.controller;

import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.service.DriveService;
import com.careerconnect.service.impl.DriveServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/drives")
public class DriveController {

    private final DriveService driveService = new DriveServiceImpl();

    @PostMapping
    public PlacementDrive createDrive(@RequestBody PlacementDrive drive) {
        return driveService.createDrive(drive);
    }

    @GetMapping("/{id}")
    public Optional<PlacementDrive> getDriveById(@PathVariable String id) {
        return driveService.getDriveById(id);
    }

    @GetMapping
    public List<PlacementDrive> getAllDrives() {
        return driveService.getAllDrives();
    }

    @PutMapping
    public PlacementDrive updateDrive(@RequestBody PlacementDrive drive) {
        return driveService.updateDrive(drive);
    }

    @DeleteMapping("/{id}")
    public String deleteDrive(@PathVariable String id) {
        driveService.deleteDrive(id);
        return "Drive Deleted Successfully";
    }
}