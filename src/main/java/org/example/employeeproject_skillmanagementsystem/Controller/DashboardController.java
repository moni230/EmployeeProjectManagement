package org.example.employeeproject_skillmanagementsystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class DashboardController{

    @GetMapping ({"/", "/dashboard"})
    public String dashboard(){
        return "dashboard";
    }

}