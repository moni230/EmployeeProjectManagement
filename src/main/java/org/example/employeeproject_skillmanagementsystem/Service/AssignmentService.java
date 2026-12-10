package org.example.employeeproject_skillmanagementsystem.Service;

import jakarta.transaction.Transactional;
import org.example.employeeproject_skillmanagementsystem.Entity.Assignment;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.AssignmentRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.EmployeeRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class AssignmentService {

    @Autowired
    ProjectRepo projectRepo;

    @Autowired
    EmployeeRepo employeeRepo;

    @Autowired
    AssignmentRepo assignmentRepo;

    @Transactional
    public List<String> assignEmployees(String projectName) {

        Project project = projectRepo
                .findByProjectName(projectName)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Project not found"));

        String projectSkills = project.getSkills();

        if (projectSkills == null || projectSkills.isBlank()) {
            throw new EmployeeNotFoundException("Project skills are empty");
        }

        List<String> requiredSkills =
                Arrays.stream(projectSkills.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList();

        List<Employees> employees = employeeRepo.findAll();

        List<String> messages = new ArrayList<>();

        for (Employees employee : employees) {

            String employeeSkills = employee.getSkills();

            if (employeeSkills == null || employeeSkills.isBlank()) {
                continue;
            }

            List<String> empSkills =
                    Arrays.stream(employeeSkills.split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .toList();

            boolean eligible = requiredSkills.stream()
                    .anyMatch(required ->
                            empSkills.stream()
                                    .anyMatch(empSkill ->
                                            empSkill.equalsIgnoreCase(required)
                                    )
                    );

            if (eligible) {

                Optional<Assignment> existingAssignment =
                        assignmentRepo.findByEmployee_EmpIdAndStatus(
                                employee.getEmpId(), "ASSIGNED");

                if (existingAssignment.isPresent()) {

                    String previousProject = existingAssignment
                            .get().getProject().getProjectName();

                    messages.add(employee.getEmpName()
                            + " is already assigned to "
                            + previousProject);

                    continue;
                }

                Assignment assignment = new Assignment();

                assignment.setEmployee(employee);
                assignment.setProject(project);
                assignment.setStatus("ASSIGNED");

                assignmentRepo.save(assignment);

                messages.add(employee.getEmpName()
                        + " successfully assigned to "
                        + projectName);
            }
        }

        if (messages.isEmpty()) {
            messages.add("No eligible employees found");
        }

        return messages;
    }

    public String unassignEmployee(
            Integer empId, Integer projectId) {

        Assignment assignment = assignmentRepo
                .findByEmployee_EmpIdAndProject_ProjectIdAndStatus(
                        empId, projectId, "ASSIGNED").orElseThrow(() -> new EmployeeNotFoundException("Active assignment not found"));

        assignment.setStatus("UNASSIGNED");

        assignmentRepo.save(assignment);

        return "Employee successfully unassigned from project";
    }

    public List<Employees> getEmployeesByProject(Integer projectId) {

        List<Assignment> assignments = assignmentRepo.findByProject_ProjectId(projectId);

        return assignments.stream()
                .map(Assignment::getEmployee)
                .toList();
    }

    public List<Employees> getUnassignedEmployees() {
        return assignmentRepo.findUnassignedEmployees();
    }

}