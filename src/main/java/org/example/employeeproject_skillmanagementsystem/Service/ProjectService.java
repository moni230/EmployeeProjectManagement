package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.AssignmentRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    @Autowired
    AssignmentRepo assignmentRepo;

    @Autowired
    ProjectRepo projectrepo;

    public List<Project> getProjects() {
        return projectrepo.findAll();
    }

    public Project addProjects(Project project) {

        if(projectrepo.existsByProjectName(project.getProjectName())){
            throw new EmployeeNotFoundException("Project name already exists!");
        }
        return projectrepo.save(project);
    }

    public Project updateProjectByName(Project project, String projectName) {

        Project existingProject = projectrepo.findByProjectName(projectName)
                .orElseThrow(() -> new EmployeeNotFoundException("Project not found: " + projectName));

        existingProject.setProjectName(projectName);
        existingProject.setSkills(project.getSkills());

        return projectrepo.save(existingProject);
    }

    public Optional<Project> viewProjectByName(String projectName) {
        if (!projectrepo.existsByProjectName(projectName)) {

            throw new EmployeeNotFoundException("Project not found!");
        }
        return projectrepo.findByProjectName(projectName);
    }

    public void deleteProjectById(int projectId) {

        Project project = projectrepo.findById(projectId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Project not found"));

        boolean hasAssignedEmployees =
                assignmentRepo.existsByProject_ProjectIdAndStatus(
                        projectId, "ASSIGNED");

        if (hasAssignedEmployees) {
            throw new EmployeeNotFoundException(
                    "Unassign employees from this project to delete this project");
        }

        projectrepo.delete(project);

    }
}