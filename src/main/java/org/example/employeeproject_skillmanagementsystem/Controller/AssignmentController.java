package org.example.employeeproject_skillmanagementsystem.Controller;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // Assign employees
    @PostMapping("/assign")
    public ResponseEntity<?> assignEmployees(
            @RequestParam String projectName) {

        List<String> result =
                assignmentService.assignEmployees(projectName);

        return ResponseEntity.ok(result);
    }

    // Unassign employee
    @PutMapping("/unassign")
    public ResponseEntity<?> unassignEmployee(
            @RequestParam Integer empId,
            @RequestParam Integer projectId) {

        String result = assignmentService.unassignEmployee(empId, projectId);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/project/{projectId}/employees")
    public ResponseEntity<?> getEmployeesByProject(
            @PathVariable Integer projectId) {

        List<Employees> employees = assignmentService.getEmployeesByProject(projectId);

        if (employees.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No employees are assigned to this project");
        }
        return ResponseEntity.ok(employees);
    }
}