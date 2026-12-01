package org.example.employeeproject_skillmanagementsystem.Service;
import org.example.employeeproject_skillmanagementsystem.Entity.Company;
import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.CompanyRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.ProjectRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    private ProjectRepo projectrepo;
    private CompanyRepo companyrepo;

    public ProjectService(ProjectRepo projectrepo, CompanyRepo companyrepo){
        this.projectrepo = projectrepo;
        this.companyrepo = companyrepo;
    }

    public List<Project> getProjects() {

        return projectrepo.findAll();

    }

    public Project addProjects(Project project) {

        if(projectrepo.existsById(project.getProjectId())){
            throw new EmployeeNotFoundException("Id already exists!");
        }
        Integer id = project.getCompany().getCompanyId();
        Company company = companyrepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Company id not exist"));

        project.setCompany(company);
        return projectrepo.save(project);
    }

    public Project updateProjectById(Project project, int projectId) {

        if(!projectrepo.existsById(projectId)){
            throw new EmployeeNotFoundException("Project details with Id: "+ projectId +" not existed");
        }
        project.setProjectId(projectId);
        return projectrepo.save(project);
    }

    public void deleteProjectById(int projectId) {
        if(!projectrepo.existsById(projectId)){
            throw new EmployeeNotFoundException("Project details with Id: "+ projectId +" not existed");
        }
        projectrepo.deleteById(projectId);
    }
}