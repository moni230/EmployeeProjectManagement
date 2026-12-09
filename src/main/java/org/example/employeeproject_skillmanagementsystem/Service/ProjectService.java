package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepo projectrepo;

    public ProjectService(ProjectRepo projectrepo) {
        this.projectrepo = projectrepo;
    }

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
        if(!projectrepo.existsByProjectName(projectName)){
            throw new EmployeeNotFoundException("Project not found!");
        }

        project.setProjectName(projectName);
        return projectrepo.save(project);
    }

    public Optional<Project> viewProjectByName(String projectName) {
        if (!projectrepo.existsByProjectName(projectName)) {

            throw new EmployeeNotFoundException("Project not found!");
        }
        return projectrepo.findByProjectName(projectName);
    }

    public void deleteProjectById(int projectId) {

        if (!projectrepo.existsById(projectId)) {
            throw new EmployeeNotFoundException(
                    "Project details with ID: " + projectId + " not found!");
        }

        projectrepo.deleteById(projectId);
    }

}