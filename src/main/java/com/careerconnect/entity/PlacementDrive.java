package com.careerconnect.entity;

import com.careerconnect.enums.DriveStatus;

import java.time.LocalDate;
import java.util.List;

public class PlacementDrive {

    private String id;
    private String companyId;
    private String role;
    private String location;
    private Double packageOffered;
    private LocalDate deadline;
    private Double minimumCgpa;
    private Integer maximumBacklogs;
    private List<String> requiredSkills;
    private DriveStatus driveStatus;

    public PlacementDrive() {
    }

    public PlacementDrive(String id,
                          String companyId,
                          String role,
                          String location,
                          Double packageOffered,
                          LocalDate deadline,
                          Double minimumCgpa,
                          Integer maximumBacklogs,
                          List<String> requiredSkills,
                          DriveStatus driveStatus) {

        this.id = id;
        this.companyId = companyId;
        this.role = role;
        this.location = location;
        this.packageOffered = packageOffered;
        this.deadline = deadline;
        this.minimumCgpa = minimumCgpa;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredSkills = requiredSkills;
        this.driveStatus = driveStatus;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getPackageOffered() {
        return packageOffered;
    }

    public void setPackageOffered(Double packageOffered) {
        this.packageOffered = packageOffered;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Double getMinimumCgpa() {
        return minimumCgpa;
    }

    public void setMinimumCgpa(Double minimumCgpa) {
        this.minimumCgpa = minimumCgpa;
    }

    public Integer getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public void setMaximumBacklogs(Integer maximumBacklogs) {
        this.maximumBacklogs = maximumBacklogs;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public DriveStatus getDriveStatus() {
        return driveStatus;
    }

    public void setDriveStatus(DriveStatus driveStatus) {
        this.driveStatus = driveStatus;
    }
}