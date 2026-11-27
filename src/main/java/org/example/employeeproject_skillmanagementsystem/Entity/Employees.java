package org.example.employeeproject_skillmanagementsystem.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Employees {

    @Id
    private int empId;
    private String empName;
    private String email;
    private String department;
    private String designation;
    private int experience;


}
