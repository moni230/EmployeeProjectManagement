package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class HomeController {

    @Autowired
    EmployeeService service;

    @RequestMapping("/")
    public String Greet(){
        return "Welcome to Employees Project Skill Dashboard";
    }

    @GetMapping("/viewall")
    public List<Employees> getEmployees(){

        return service.getAllEmployees();
    }
    @PostMapping("/addemployees")
    public  ResponseEntity<Employees> addEmployee(@RequestBody Employees employees){
        return ResponseEntity.ok(service.addEmployees(employees));

    }
    @PutMapping("/updateemployee/{empId}")
    public  ResponseEntity<Employees> updateEmployee(@PathVariable int empId,  @RequestBody Employees employees){
        return ResponseEntity.ok(service.updateEmployeeById(employees, empId));

    }
    @DeleteMapping("/deleteemployee/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int empId){
        service.deleteEmployeeById(empId);
        return ResponseEntity.ok("Student details deleted");

    }
    @GetMapping("/viewemployee/{empId}")
    public  ResponseEntity<Optional<Employees>> viewEmployee(@PathVariable int empId){
        return ResponseEntity.ok(service.viewEmployeeById(empId));

    }

}