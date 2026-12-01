package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Company;
import org.example.employeeproject_skillmanagementsystem.Service.CompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class CompanyController {

    private CompanyService companyservice;

    public CompanyController(CompanyService companyservice){
        this.companyservice = companyservice;
    }

    @GetMapping("/company")
    public List<Company> getCompany(){
        return companyservice.getCompanys();
    }

    @PostMapping("/addcompany")
    public ResponseEntity<Company> addCompany(@RequestBody Company company){
        return ResponseEntity.ok(companyservice.addCompanies(company));
    }

    @PutMapping("/updatecompany/{companyId}")
    public ResponseEntity<Company> updateCompany(@PathVariable int companyId, @RequestBody Company company){
        return ResponseEntity.ok(companyservice.updateCompanyById(company, companyId));
    }

    @DeleteMapping("/deletecompany/{companyId}")
    public ResponseEntity<String> deleteCompany(@PathVariable int companyId){
        companyservice.deleteCompanyById(companyId);
        return ResponseEntity.ok("Company details deleted successfully!");
    }
}