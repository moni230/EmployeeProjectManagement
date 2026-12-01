package org.example.employeeproject_skillmanagementsystem.Controller;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.Service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProjectController {

    private ProjectService projectservice;

    public ProjectController(ProjectService projectservice){
        this.projectservice = projectservice;
    }

    @GetMapping("/project")
    public List<Project> getProject(){

        return projectservice.getProjects();
    }

    @PostMapping("/addproject")
    public ResponseEntity<Project> addProject(@RequestBody Project project){

        return ResponseEntity.ok(projectservice.addProjects(project));
    }

    @PutMapping("/updateproject/{projectId}")
    public ResponseEntity<Project> updateProject(@RequestBody Project project, @PathVariable int projectId){

        return ResponseEntity.ok(projectservice.updateProjectById(project,projectId));
    }

    @DeleteMapping("/deleteproject/{projectId}")
    public ResponseEntity<String> deleteProject(@PathVariable int projectId){
        projectservice.deleteProjectById(projectId);
        return ResponseEntity.ok("Project deleted successfully!");
    }
}