package com.careerconnect.service;

import com.careerconnect.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student registerStudent(Student student);

    Optional<Student> getStudentById(String id);

    Optional<Student> getStudentByEmail(String email);

    List<Student> getAllStudents();

    Student updateStudent(Student student);

    void deleteStudent(String id);

}