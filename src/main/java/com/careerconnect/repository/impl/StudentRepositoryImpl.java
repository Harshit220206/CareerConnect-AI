package com.careerconnect.repository.impl;

import com.careerconnect.entity.Student;
import com.careerconnect.repository.StudentRepository;

import java.util.*;

public class StudentRepositoryImpl implements StudentRepository {

    private static final Map<String, Student> studentDatabase = new HashMap<>();

    @Override
    public Student save(Student student) {
        studentDatabase.put(student.getId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(String id) {
        return Optional.ofNullable(studentDatabase.get(id));
    }

    @Override
    public Optional<Student> findByEmail(String email) {

        return studentDatabase.values()
                .stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(studentDatabase.values());
    }

    @Override
    public Student update(Student student) {

        studentDatabase.put(student.getId(), student);

        return student;
    }

    @Override
    public void deleteById(String id) {

        studentDatabase.remove(id);

    }
}