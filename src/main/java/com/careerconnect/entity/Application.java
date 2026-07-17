package com.careerconnect.entity;

import com.careerconnect.enums.ApplicationStatus;

import java.time.LocalDateTime;

public class Application {

    private String id;
    private String studentId;
    private String driveId;
    private ApplicationStatus applicationStatus;
    private LocalDateTime appliedAt;

    public Application() {
    }

    public Application(String id,
                       String studentId,
                       String driveId,
                       ApplicationStatus applicationStatus,
                       LocalDateTime appliedAt) {
        this.id = id;
        this.studentId = studentId;
        this.driveId = driveId;
        this.applicationStatus = applicationStatus;
        this.appliedAt = appliedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getDriveId() {
        return driveId;
    }

    public void setDriveId(String driveId) {
        this.driveId = driveId;
    }

    public ApplicationStatus getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(ApplicationStatus applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }
}