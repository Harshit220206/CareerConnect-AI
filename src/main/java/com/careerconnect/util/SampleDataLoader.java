package com.careerconnect.util;

import com.careerconnect.entity.Company;
import com.careerconnect.entity.PlacementDrive;
import com.careerconnect.entity.Student;
import com.careerconnect.enums.DriveStatus;
import com.careerconnect.service.CompanyService;
import com.careerconnect.service.DriveService;
import com.careerconnect.service.StudentService;

import java.time.LocalDate;
import java.util.Arrays;

public class SampleDataLoader {

    public static void loadSampleData(StudentService studentService,
                                      CompanyService companyService,
                                      DriveService driveService) {

        // Student 1
        studentService.registerStudent(new Student(
                "S001",
                "Harshit Chauhan",
                "harshit@gmail.com",
                "B.Tech AIML",
                2026,
                8.8,
                0,
                Arrays.asList("Java", "Spring Boot", "SQL")
        ));

        // Student 2
        studentService.registerStudent(new Student(
                "S002",
                "Rahul Sharma",
                "rahul@gmail.com",
                "B.Tech CSE",
                2025,
                7.4,
                2,
                Arrays.asList("Java", "Python")
        ));

        // Company
        companyService.addCompany(new Company(
                "C001",
                "Google",
                "Technology",
                "Leading technology company"
        ));

        // Placement Drive
        driveService.createDrive(new PlacementDrive(
                "D001",
                "C001",
                "Software Engineer",
                "Bangalore",
                25.0,
                LocalDate.now().plusDays(30),
                8.0,
                0,
                Arrays.asList("Java", "Spring Boot", "SQL"),
                DriveStatus.OPEN
        ));
    }
}