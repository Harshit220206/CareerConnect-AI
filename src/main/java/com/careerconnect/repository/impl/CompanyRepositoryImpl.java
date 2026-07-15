package com.careerconnect.repository.impl;

import com.careerconnect.entity.Company;
import com.careerconnect.repository.CompanyRepository;

import java.util.*;

public class CompanyRepositoryImpl implements CompanyRepository {

    private static final Map<String, Company> companyDatabase = new HashMap<>();

    @Override
    public Company save(Company company) {
        companyDatabase.put(company.getId(), company);
        return company;
    }

    @Override
    public Optional<Company> findById(String id) {
        return Optional.ofNullable(companyDatabase.get(id));
    }

    @Override
    public List<Company> findAll() {
        return new ArrayList<>(companyDatabase.values());
    }

    @Override
    public Company update(Company company) {
        companyDatabase.put(company.getId(), company);
        return company;
    }

    @Override
    public void deleteById(String id) {
        companyDatabase.remove(id);
    }
}