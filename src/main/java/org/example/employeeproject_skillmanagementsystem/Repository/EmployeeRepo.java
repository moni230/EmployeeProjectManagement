package org.example.employeeproject_skillmanagementsystem.Repository;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employees, Integer> {

}