package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.ProjectEmployee;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.Service.ProjectEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ProjectEmployeeController {

    @Autowired
    private ProjectEmployeeService projectemployeeservice;

    // REST APIs

    @PostMapping("/addempprg")
    @ResponseBody
    public ProjectEmployee addempPrg(
            @RequestBody ProjectEmployee projectemployee) {

        return projectemployeeservice.addempProjects(projectemployee);
    }

    @GetMapping("/viewemp/projectId/{projectId}")
    @ResponseBody
    public List<Employees> viewEmpByPrg(@PathVariable Integer projectId) {

        return projectemployeeservice.viewEmpByPrgId(projectId);
    }

    @GetMapping("/viewprg/employeeId/{empId}")
    @ResponseBody
    public List<Project> viewPrgByEmp(@PathVariable int empId) {

        return projectemployeeservice.viewPrgByEmpId(empId);
    }

    @DeleteMapping("/deleteemp/assignId/{id}")
    @ResponseBody
    public ResponseEntity<String> deleteEmpById(@PathVariable int id) {

        projectemployeeservice.removeEmpById(id);

        return ResponseEntity.ok("Employees removed from the project");
    }


    // THYMELEAF

    @GetMapping("/assignments")
    public String assignmentPage(Model model) {

        ProjectEmployee assignment = new ProjectEmployee();
        assignment.setEmployee(new Employees());
        assignment.setProject(new Project());

        model.addAttribute(
                "assignments", projectemployeeservice.getAllAssignments());

        model.addAttribute("assignment", assignment);

        return "assignments";
    }

    @PostMapping("/saveassignment")
    public String saveAssignment(
            @ModelAttribute("assignment") ProjectEmployee assignment,
            RedirectAttributes redirectAttributes) {

        projectemployeeservice.addempProjects(assignment);

        redirectAttributes.addFlashAttribute(
                "message", "Employee assigned to project successfully!");

        return "redirect:/assignments";
    }

    @GetMapping("/editassignment/{id}")
    public String editAssignment(
            @PathVariable int id,
            Model model) {

        model.addAttribute(
                "assignment", projectemployeeservice.viewAssignmentById(id));

        return "edit-assignments";
    }

    @PostMapping("/updateassignment-page/{id}")
    public String updateAssignment(
            @PathVariable int id,
            @ModelAttribute("assignment") ProjectEmployee assignment,
            RedirectAttributes redirectAttributes) {

        projectemployeeservice.updateAssignment(assignment, id);

        redirectAttributes.addFlashAttribute(
                "message", "Assignment updated successfully!");

        return "redirect:/assignments";
    }

    @PostMapping("/deleteassignment-page/{id}")
    public String deleteAssignmentPage(
            @PathVariable int id,
            RedirectAttributes redirectAttributes) {

        projectemployeeservice.removeEmpById(id);

        redirectAttributes.addFlashAttribute(
                "message", "Assignment deleted successfully!");

        return "redirect:/assignments";
    }
}
