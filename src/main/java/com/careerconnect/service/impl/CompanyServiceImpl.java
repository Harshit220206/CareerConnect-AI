package com.careerconnect.service.impl;

import com.careerconnect.entity.Company;
import com.careerconnect.repository.CompanyRepository;
import com.careerconnect.repository.impl.CompanyRepositoryImpl;
import com.careerconnect.service.CompanyService;

import java.util.List;
import java.util.Optional;

public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository repository = new CompanyRepositoryImpl();

    @Override
    public Company addCompany(Company company) {
        return repository.save(company);
    }

    @Override
    public Optional<Company> getCompanyById(String id) {
        return repository.findById(id);
    }

    @Override
    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    @Override
    public Company updateCompany(Company company) {
        return repository.update(company);
    }

    @Override
    public void deleteCompany(String id) {
        repository.deleteById(id);
    }
}