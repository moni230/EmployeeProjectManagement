package org.example.employeeproject_skillmanagementsystem.Service;

import org.example.employeeproject_skillmanagementsystem.Entity.EmployeeSkills;
import org.example.employeeproject_skillmanagementsystem.Entity.Employees;
import org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler.EmployeeNotFoundException;
import org.example.employeeproject_skillmanagementsystem.Repository.EmployeeRepo;
import org.example.employeeproject_skillmanagementsystem.Repository.EmployeesskillRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class EmployeesskillService {

        private final EmployeesskillRepo skillRepo;
        private final EmployeeRepo repo;

        public EmployeesskillService(
                EmployeesskillRepo skillRepo,
                EmployeeRepo repo) {

            this.skillRepo = skillRepo;
            this.repo = repo;
        }

        public EmployeeSkills addSkills(EmployeeSkills skills) {

            boolean exists = skillRepo.existsById(skills.getSkillId());

            if (exists) {
                throw new EmployeeNotFoundException(
                        "Skill Id already exists!");
            }

            Integer id = skills.getEmployees().getEmpId();

            Employees employee = repo.findById(id)
                    .orElseThrow(() ->
                            new EmployeeNotFoundException(
                                    "Employee not existed!"));

            skills.setEmployees(employee);

            return skillRepo.save(skills);
        }

    public List<EmployeeSkills> viewempSkills() {

      return skillRepo.findAll();
    }

    public EmployeeSkills updateSkillById(EmployeeSkills skills, int skillId) {

        if(!skillRepo.existsById(skillId)) {
            throw new EmployeeNotFoundException("Skill Id doesn't existed!");
        }

        Integer id = skills.getEmployees().getEmpId();
        repo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found!"));

        skills.setSkillId(skillId);
        return skillRepo.save(skills);
    }

    public void deleteSkillById(int skillId) {
        if(skillRepo.existsById(skillId)) {
            skillRepo.deleteById(skillId);
        }

       else{
            throw new EmployeeNotFoundException("Skill Id doesn't existed!");
        }

    }

    public EmployeeSkills viewSkillById(int skillId){
          return  skillRepo.findById(skillId).orElseThrow(()-> new EmployeeNotFoundException("Skill not found"));
    }
}


