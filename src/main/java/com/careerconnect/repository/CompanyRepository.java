package com.careerconnect.repository;

import com.careerconnect.entity.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository {

    Company save(Company company);

    Optional<Company> findById(String id);

    List<Company> findAll();

    Company update(Company company);

    void deleteById(String id);

}