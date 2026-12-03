package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeService service;

//    @RequestMapping("/")
//    public String Greet(){
//        return "Welcome to Employees Project Skill Dashboard";
//    }

    @GetMapping("/viewall")
    @ResponseBody
    public List<Employees> getEmployees(){

        return service.getAllEmployees();
        // return "employees";
    }
    @PostMapping("/addemployees")
    @ResponseBody
    public  ResponseEntity<Employees> addEmployee(@RequestBody Employees employees){
        return ResponseEntity.ok(service.addEmployees(employees));

    }
    @PutMapping("/updateemployee/{empId}")
    @ResponseBody
    public  ResponseEntity<Employees> updateEmployee(@PathVariable int empId,  @RequestBody Employees employees){
        return ResponseEntity.ok(service.updateEmployeeById(employees, empId));

    }
    @DeleteMapping("/deleteemployee/{empId}")
    @ResponseBody
    public ResponseEntity<String> deleteEmployee(@PathVariable int empId){
        service.deleteEmployeeById(empId);
        return ResponseEntity.ok("Student details deleted");

    }
    @GetMapping("/viewemployee/{empId}")
    @ResponseBody
    public  ResponseEntity<Optional<Employees>> viewEmployee(@PathVariable int empId){
        return ResponseEntity.ok(service.viewEmployeeById(empId));

    }

    @GetMapping("/employees")
    public String employeesPage(Model model){

        model.addAttribute("employees", service.getAllEmployees());
        model.addAttribute("employee", new Employees());

        return "employees";
    }

    @PostMapping("/saveemployee")
    public String saveemployeePage(@ModelAttribute Employees employees){
         service.addEmployees(employees);
         return "redirect:/employees";
    }
}