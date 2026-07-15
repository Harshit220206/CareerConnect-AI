package com.careerconnect.service.impl;

import com.careerconnect.entity.Student;
import com.careerconnect.repository.StudentRepository;
import com.careerconnect.repository.impl.StudentRepositoryImpl;
import com.careerconnect.service.StudentService;

import java.util.List;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository = new StudentRepositoryImpl();

    @Override
    public Student registerStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public Optional<Student> getStudentById(String id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Student> getStudentByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public Student updateStudent(Student student) {
        return repository.update(student);
    }

    @Override
    public void deleteStudent(String id) {
        repository.deleteById(id);
    }
}