package org.example.employeeproject_skillmanagementsystem.Repository;

import org.example.employeeproject_skillmanagementsystem.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepo extends JpaRepository<Project, Integer> {


}
