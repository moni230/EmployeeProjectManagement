package org.example.employeeproject_skillmanagementsystem.Repository;

import org.example.employeeproject_skillmanagementsystem.Entity.EmployeeSkills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeesskillRepo extends JpaRepository<EmployeeSkills, Integer> {

}
