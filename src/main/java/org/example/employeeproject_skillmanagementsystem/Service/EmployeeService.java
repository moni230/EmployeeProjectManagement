package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo repo;

    public List<Employees> getAllEmployees() {

        return repo.findAll();
    }

    public Employees addEmployees(Employees employees) {

        return repo.save(employees);
    }

    public Employees updateEmployeeById(Employees employees, int empId) {

        boolean exists = repo.existsById(empId);

        if(exists){
            employees.setEmpId(empId);
            return repo.save(employees);
        }

        else{
            throw new EmployeeNotFoundException("Employee details not found with this id: "+ empId);
        }
    }

    public void deleteEmployeeById(int empId) {

        boolean exists = repo.existsById(empId);
        if(exists){
            repo.deleteById(empId);
        }
        else{
            throw new EmployeeNotFoundException("Employee details not found with this id: "+ empId);
        }
    }

    public Optional<Employees> viewEmployeeById(int empId) {

        boolean exists = repo.existsById(empId);
        if(exists){
           return repo.findById(empId);
        }
        else{
            throw new EmployeeNotFoundException("Employee details not found with this id: "+ empId);
        }
    }
}
