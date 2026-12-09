package org.example.employeeproject_skillmanagementsystem.Controller;
import org.example.employeeproject_skillmanagementsystem.Entity.EmployeeSkills;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.Service.EmployeesskillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class SkillsController {

    @Autowired
    EmployeesskillService skillService;

    @PostMapping("/skill")
    @ResponseBody
    public ResponseEntity<EmployeeSkills> addSkill(@RequestBody EmployeeSkills skills){

         return ResponseEntity.ok(skillService.addSkills(skills));
    }

    @GetMapping("/viewskill")
    @ResponseBody
    public List<EmployeeSkills> viewSkill(){

        return skillService.viewempSkills();
    }

    @PutMapping("/skill/{skillId}")
    @ResponseBody
    public ResponseEntity<EmployeeSkills> updateSkill(@RequestBody EmployeeSkills skills, @PathVariable int skillId){

        return ResponseEntity.ok(skillService.updateSkillById(skills, skillId));
    }

    @DeleteMapping("/skill/{skillId}")
    @ResponseBody
    public ResponseEntity<String> deleteSkill(@PathVariable int skillId){

        skillService.deleteSkillById(skillId);
        return ResponseEntity.ok("employees skill details deleted successfully!");
    }


    //Thymeleaf

    @GetMapping("/skills")
    public String skillsPage(Model model) {

        EmployeeSkills skill = new EmployeeSkills();
        skill.setEmployees(new Employees());

        model.addAttribute("skills", skillService.viewempSkills());
        model.addAttribute("skill", skill);

        return "skills";
    }


    @PostMapping("/saveskill")
    public String saveSkill(
            @ModelAttribute("skill") EmployeeSkills skills,
            RedirectAttributes redirectAttributes) {

        skillService.addSkills(skills);

        redirectAttributes.addFlashAttribute(
                "message", "Employee skill added successfully!");

        return "redirect:/skills";
    }


    @GetMapping("/editskill/{skillId}")
    public String editSkill(
            @PathVariable int skillId,
            Model model) {

        model.addAttribute(
                "skill", skillService.viewSkillById(skillId));

        return "edit-skills";
    }


    @PostMapping("/updateskill-page/{skillId}")
    public String updateSkillPage(
            @PathVariable int skillId,
            @ModelAttribute("skill") EmployeeSkills skills,
            RedirectAttributes redirectAttributes) {

        skillService.updateSkillById(skills, skillId);

        redirectAttributes.addFlashAttribute(
                "message", "Employee skill updated successfully!");

        return "redirect:/skills";
    }


    @PostMapping("/deleteskill-page/{skillId}")
    public String deleteSkillPage(
            @PathVariable int skillId,
            RedirectAttributes redirectAttributes) {

        skillService.deleteSkillById(skillId);

        redirectAttributes.addFlashAttribute(
                "message", "Employee skill deleted successfully!");

        return "redirect:/skills";
    }

    }