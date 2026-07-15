package com.careerconnect;

import com.careerconnect.service.CompanyService;
import com.careerconnect.service.DriveService;
import com.careerconnect.service.StudentService;
import com.careerconnect.service.impl.CompanyServiceImpl;
import com.careerconnect.service.impl.DriveServiceImpl;
import com.careerconnect.service.impl.StudentServiceImpl;
import com.careerconnect.util.SampleDataLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CareerconnectAiApplication {

    public static void main(String[] args) {

        StudentService studentService = new StudentServiceImpl();
        CompanyService companyService = new CompanyServiceImpl();
        DriveService driveService = new DriveServiceImpl();

        SampleDataLoader.loadSampleData(
                studentService,
                companyService,
                driveService
        );

        SpringApplication.run(CareerconnectAiApplication.class, args);
    }
}