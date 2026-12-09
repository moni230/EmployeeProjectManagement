package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.Entity.ProjectEmployee;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.EmployeeRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectEmployeeRepository;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectEmployeeService {

    private final ProjectEmployeeRepository projectemployeerepository;
    private final EmployeeRepo employeerepo;
    private final ProjectRepo projectrepo;

    public ProjectEmployeeService(
            ProjectEmployeeRepository projectemployeerepository,
            EmployeeRepo employeerepo,
            ProjectRepo projectrepo) {

        this.projectemployeerepository = projectemployeerepository;
        this.employeerepo = employeerepo;
        this.projectrepo = projectrepo;
    }

    // Add assignment

    public ProjectEmployee addempProjects(ProjectEmployee projectemployee) {

        Integer empId = projectemployee.getEmployee().getEmpId();
        Integer prgId = projectemployee.getProject().getProjectId();

        Project project = projectrepo.findById(prgId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Project does not exist!"));

        Employees employee = employeerepo.findById(empId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee does not exist!"));

        projectemployee.setEmployee(employee);
        projectemployee.setProject(project);

        return projectemployeerepository.save(projectemployee);
    }

    // View all assignments

    public List<ProjectEmployee> getAllAssignments() {
        return projectemployeerepository.findAll();
    }

    // View assignment by ID

    public ProjectEmployee viewAssignmentById(int id) {
        return projectemployeerepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Assignment not found!"));
    }

    // Update assignment

    public ProjectEmployee updateAssignment(ProjectEmployee assignment, int id) {

        if (!projectemployeerepository.existsById(id)) {
            throw new EmployeeNotFoundException("Assignment ID not found!");
        }

        Integer empId = assignment.getEmployee().getEmpId();
        Integer projectId = assignment.getProject().getProjectId();

        Employees employee = employeerepo.findById(empId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee does not exist!"));

        Project project = projectrepo.findById(projectId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Project does not exist!"));

        assignment.setId(id);
        assignment.setEmployee(employee);
        assignment.setProject(project);

        return projectemployeerepository.save(assignment);
    }

    // View employees by project ID

    public List<Employees> viewEmpByPrgId(Integer projectId) {

        if (!projectemployeerepository.existsByProject_ProjectId(projectId)) {
            throw new EmployeeNotFoundException("Project ID does not exist!");
        }

        List<ProjectEmployee> empDetails =
                projectemployeerepository.findByProject_ProjectId(projectId);

        List<Employees> employees = new ArrayList<>();

        for (ProjectEmployee empDetail : empDetails) {
            employees.add(empDetail.getEmployee());
        }

        return employees;
    }

    // View projects by employee ID

    public List<Project> viewPrgByEmpId(int empId) {

        if (!projectemployeerepository.existsByEmployee_EmpId(empId)) {
            throw new EmployeeNotFoundException("Employee ID does not exist!");
        }

        List<ProjectEmployee> prgDetails =
                projectemployeerepository.findByEmployee_EmpId(empId);

        List<Project> projects = new ArrayList<>();

        for (ProjectEmployee prgDetail : prgDetails) {
            projects.add(prgDetail.getProject());
        }

        return projects;
    }

    // Delete assignment

    public void removeEmpById(int id) {

        if (!projectemployeerepository.existsById(id)) {
            throw new EmployeeNotFoundException("Assignment ID not found!");
        }

        projectemployeerepository.deleteById(id);
    }
}
