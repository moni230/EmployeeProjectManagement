package org.example.employeeproject_skillmanagementsystem.Repository;
import org.example.employeeproject_skillmanagementsystem.Entity.Assignment;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentRepo
        extends JpaRepository<Assignment, Integer> {

    Optional<Assignment> findByEmployee_EmpIdAndStatus(
            Integer empId, String status);

    Optional<Assignment> findByEmployee_EmpIdAndProject_ProjectIdAndStatus(
            Integer empId, Integer projectId, String status);

    List<Assignment> findByProject_ProjectIdAndStatus(Integer projectId, String status);

    @Query("""
        SELECT e FROM Employees e
        WHERE NOT EXISTS (
            SELECT a FROM Assignment a
            WHERE a.employee = e
            AND a.status = 'ASSIGNED'
        ) 
        """)
    List<Employees> findUnassignedEmployees();
    boolean existsByEmployee_EmpIdAndStatus(Integer empId, String status);
    boolean existsByProject_ProjectIdAndStatus(Integer projectId, String status);
}