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

   private ProjectEmployeeRepository  projectemployeerepository;
   private EmployeeRepo employeerepo;
   private ProjectRepo projectrepo;

   private ProjectEmployee projectemployee;

    public ProjectEmployeeService( ProjectEmployeeRepository  projectemployeerepository, EmployeeRepo employeerepo,
                                   ProjectRepo projectrepo){
        this.projectemployeerepository = projectemployeerepository;
        this.employeerepo = employeerepo;
        this.projectrepo = projectrepo;
    }
    public ProjectEmployee addempProjects(ProjectEmployee projectemployee) { 
                   Integer empId  =  projectemployee.getEmployee().getEmpId();
                   Integer prgId = projectemployee.getProject().getProjectId();

                   Project project = projectrepo.findById(prgId).orElseThrow(()-> new EmployeeNotFoundException("Project not exist!"));
                   Employees employee = employeerepo.findById(empId).orElseThrow(()->new EmployeeNotFoundException("Employee not exist!"));

                   projectemployee.setEmployee(employee);
                   projectemployee.setProject(project);

                   return projectemployeerepository.save(projectemployee);
    }

    public List<Employees> viewEmpByPrgId(Integer projectId) {

        if(!projectemployeerepository.existsByProject_ProjectId(projectId)){
            throw new EmployeeNotFoundException("project id not exists!");
        }

        List<ProjectEmployee> emp_details = projectemployeerepository.findByProject_ProjectId(projectId);

        List<Employees> employees = new ArrayList<>();

        for (ProjectEmployee emp_detail: emp_details){

            employees.add(emp_detail.getEmployee());
        }

        if(employees == null){
            throw new EmployeeNotFoundException("No Employees are assigned to this project");
        }
        return employees;
    }

    public List<Project> viewPrgByEmpId(int empId) {

        if(!projectemployeerepository.existsByEmployee_EmpId(empId)){
            throw new EmployeeNotFoundException("Employee id not exists!");
        }
        List<ProjectEmployee> prgDetails = projectemployeerepository.findByEmployee_EmpId(empId);
        List<Project> project =  new ArrayList<>();

        for(ProjectEmployee prgDetail: prgDetails){
            project.add(prgDetail.getProject());
        }
         return project;
    }

    public void removeEmpById(int id) {
        if(!projectemployeerepository.existsById(id)){
            throw new EmployeeNotFoundException("Employee not assigned to this project id");
        }
        projectemployeerepository.deleteById(projectemployee.getId());

    }
}