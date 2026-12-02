package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.Entity.ProjectEmployee;
import org.example.employeeproject_skillmanagementsystem.Service.ProjectEmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProjectEmployeeController {

    private ProjectEmployeeService projectemployeeservice;

    public ProjectEmployeeController(ProjectEmployeeService projectemployeeservice){
        this.projectemployeeservice = projectemployeeservice;
    }

    @PostMapping("/addempprg")
    public ProjectEmployee addempPrg(@RequestBody ProjectEmployee projectemployee){
        return projectemployeeservice.addempProjects(projectemployee);
    }

    @GetMapping("/viewemp/{projectId}")

    public List<Employees> viewEmpByPrg(@PathVariable Integer projectId){

        return projectemployeeservice.viewEmpByPrgId(projectId);
    }

    @GetMapping("/viewprg/{empId}")

    public List<Project> viewEmpByPrg(@PathVariable int empId){

        return projectemployeeservice.viewPrgByEmpId(empId);
    }

    @DeleteMapping("/deleteemp/{id}")

    public ResponseEntity<String> deleteEmpById(@PathVariable int id){

        projectemployeeservice.removeEmpById(id);
       return ResponseEntity.ok("Employees removed from the project");
    }

}