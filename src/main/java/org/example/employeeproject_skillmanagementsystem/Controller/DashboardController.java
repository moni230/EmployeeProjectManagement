package org.example.employeeproject_skillmanagementsystem.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController{

    @GetMapping ({"/", "/dashboard"})
    public String dashboard(){
        return "dashboard";
    }

    @GetMapping("/skillspage")
    public String skillsPage() {
        return "skills";
    }

    @GetMapping("/companiesPage")
    public String companiesPage() {
        return "companies";
    }

    @GetMapping("/projectsPage")
    public String projectsPage() {
        return "projects";
    }

    @GetMapping("/assignmentsPage")
    public String assignmentsPage() {
        return "assignments";
    }

    @GetMapping("/search")
    public String searchPage() {
        return "search";
    }
}