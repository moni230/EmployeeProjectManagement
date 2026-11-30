package org.example.employeeproject_skillmanagementsystem.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class EmployeeSkills {
    @Id
    private int skillId;

    @ManyToOne
    @JoinColumn(name = "empId")
    private Employees employees;

    private String skillName;

}