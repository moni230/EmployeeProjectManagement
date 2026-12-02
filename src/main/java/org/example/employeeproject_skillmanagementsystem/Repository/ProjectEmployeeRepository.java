package org.example.employeeproject_skillmanagementsystem.Repository;

import org.example.employeeproject_skillmanagementsystem.Entity.ProjectEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectEmployeeRepository extends JpaRepository<ProjectEmployee, Integer> {

    List<ProjectEmployee> findByProject_ProjectId(Integer projectId);
    boolean existsByProject_ProjectId(Integer projectId);

    boolean existsByEmployee_EmpId(Integer empId);
    List<ProjectEmployee> findByEmployee_EmpId(Integer projectId);
}
