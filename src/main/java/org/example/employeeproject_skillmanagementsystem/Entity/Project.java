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
public class Project {

    @Id
    private Integer projectId;
    private String projectName;

    @ManyToOne
    @JoinColumn(name = "companyId")
    private Company company;
}
