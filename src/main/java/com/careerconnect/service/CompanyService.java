package com.careerconnect.service;

import com.careerconnect.entity.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyService {

    Company addCompany(Company company);

    Optional<Company> getCompanyById(String id);

    List<Company> getAllCompanies();

    Company updateCompany(Company company);

    void deleteCompany(String id);

}