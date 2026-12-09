package org.example.employeeproject_skillmanagementsystem.Controller;

import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeService service;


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
    public String saveemployeePage(@ModelAttribute Employees employees, RedirectAttributes redirectAttributes){
        Employees savedEmployee =  service.addEmployees(employees);
         redirectAttributes.addFlashAttribute("message", "Employee added successfully!");
         return "redirect:/employees";
    }
    @GetMapping("/editemployee/{empId}")
    public String editEmployee(@PathVariable int empId, Model model) {

        Employees employee = service.viewEmployeeById(empId)
                .orElseThrow();

        model.addAttribute("employee", employee);

        return "edit-employees";
    }

    // Update employee
    @PostMapping("/updateemployee-page/{empId}")
    public String updateEmployeePage(
            @PathVariable int empId,
            @ModelAttribute Employees employees,
            RedirectAttributes redirectAttributes) {

        service.updateEmployeeById(employees, empId);

        redirectAttributes.addFlashAttribute(
                "message", "Employee updated successfully!");

        return "redirect:/employees";
    }

    // Delete employee
    @PostMapping("/deleteemployee-page/{empId}")
    public String deleteEmployeePage(
            @PathVariable int empId,
            RedirectAttributes redirectAttributes) {

        service.deleteEmployeeById(empId);

        redirectAttributes.addFlashAttribute(
                "message", "Employee deleted successfully!");

        return "redirect:/employees";
    }

}