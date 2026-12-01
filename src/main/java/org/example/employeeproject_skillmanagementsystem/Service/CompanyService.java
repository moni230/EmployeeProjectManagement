package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.Company;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.CompanyRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompanyService {

    private CompanyRepo companyrepo;

    public CompanyService(CompanyRepo companyrepo){
        this.companyrepo = companyrepo;
    }

    public List<Company> getCompanys() {
        return companyrepo.findAll();
    }

    public Company addCompanies(Company company) {

        if(companyrepo.existsById(company.getCompanyId())){
            throw new EmployeeNotFoundException("ID already exists!");
        }
          return companyrepo.save(company);

    }

    public Company updateCompanyById(Company company, int companyId) {

        if(!companyrepo.existsById(companyId)){
            throw new EmployeeNotFoundException("Company details with this ID is not exist!");
        }
        company.setCompanyId(companyId);
        return companyrepo.save(company);
    }

    public void deleteCompanyById(int companyId) {

        if(companyrepo.existsById(companyId)){
            companyrepo.deleteById(companyId);
        }
    else {
            throw new EmployeeNotFoundException("Company details with this ID is not exist!");
        }
    }
}