package org.example.employeeproject_skillmanagementsystem.Controller;
import org.example.employeeproject_skillmanagementsystem.Entity.EmployeeSkills;
import org.example.employeeproject_skillmanagementsystem.Service.EmployeesskillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SkillsController {

    @Autowired
    EmployeesskillService skillService;

    @PostMapping("/skill")
    public ResponseEntity<EmployeeSkills> addSkill(@RequestBody EmployeeSkills skills){

         return ResponseEntity.ok(skillService.addSkills(skills));
    }

    @GetMapping("/viewskill")
    public List<EmployeeSkills> viewSkill(){

        return skillService.viewempSkills();
    }

    @PutMapping("/skill/{skillId}")
    public ResponseEntity<EmployeeSkills> updateSkill(@RequestBody EmployeeSkills skills, @PathVariable int skillId){

        return ResponseEntity.ok(skillService.updateSkillById(skills, skillId));
    }

    @DeleteMapping("/skill/{skillId}")
    public ResponseEntity<String> deleteSkill(@PathVariable int skillId){

        skillService.deleteSkillById(skillId);
        return ResponseEntity.ok("employees skill details deleted successfully!");
    }


}