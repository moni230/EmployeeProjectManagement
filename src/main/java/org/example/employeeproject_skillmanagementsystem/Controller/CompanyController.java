package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Company;
import org.example.employeeproject_skillmanagementsystem.Service.CompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CompanyController {

    private CompanyService companyservice;

    public CompanyController(CompanyService companyservice) {
        this.companyservice = companyservice;
    }

    @GetMapping("/company")
    @ResponseBody
    public List<Company> getCompany() {
        return companyservice.getCompanys();
    }

    @PostMapping("/addcompany")
    @ResponseBody
    public ResponseEntity<Company> addCompany(@RequestBody Company company) {
        return ResponseEntity.ok(companyservice.addCompanies(company));
    }

    @PutMapping("/updatecompany/{companyId}")
    @ResponseBody
    public ResponseEntity<Company> updateCompany(@PathVariable int companyId, @RequestBody Company company) {
        return ResponseEntity.ok(companyservice.updateCompanyById(company, companyId));
    }

    @DeleteMapping("/deletecompany/{companyId}")
    @ResponseBody
    public ResponseEntity<String> deleteCompany(@PathVariable int companyId) {
        companyservice.deleteCompanyById(companyId);
        return ResponseEntity.ok("Company details deleted successfully!");
    }

    // thymeleaf

    @GetMapping("/companies")
    public String companyPage(Model model) {

        model.addAttribute("companies", companyservice.getCompanys());
        model.addAttribute("company", new Company());

        return "companies";
    }

    @PostMapping("/savecompany")
    public String saveCompany(
            @ModelAttribute("company") Company company,
            RedirectAttributes redirectAttributes) {

        companyservice.addCompanies(company);

        redirectAttributes.addFlashAttribute(
                "message", "Company added successfully!");

        return "redirect:/companies";
    }

    @GetMapping("/editcompany/{companyId}")
    public String editCompany(
            @PathVariable int companyId,
            Model model) {

        Company company = companyservice.getCompanys()
                .stream()
                .filter(c -> c.getCompanyId().equals(companyId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Company not found!"));

        model.addAttribute("company", company);

        return "edit-companies";
    }

    @PostMapping("/updatecompany-page/{companyId}")
    public String updateCompanyPage(
            @PathVariable int companyId,
            @ModelAttribute("company") Company company,
            RedirectAttributes redirectAttributes) {

        companyservice.updateCompanyById(company, companyId);

        redirectAttributes.addFlashAttribute(
                "message", "Company updated successfully!");

        return "redirect:/companies";
    }

    @PostMapping("/deletecompany-page/{companyId}")
    public String deleteCompanyPage(
            @PathVariable int companyId,
            RedirectAttributes redirectAttributes) {

        companyservice.deleteCompanyById(companyId);

        redirectAttributes.addFlashAttribute(
                "message", "Company deleted successfully!");

        return "redirect:/companies";
    }
}