package com.example.petscheduler.controller;

import com.example.petscheduler.Employee;
import com.example.petscheduler.enums.EmployeeSkill;
import com.example.petscheduler.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @PutMapping("/{employeeId}/skills")
    public void setAvailability(@PathVariable Long employeeId,
                                @RequestBody Set<EmployeeSkill> skills) {
        employeeService.setAvailability(employeeId, skills);
    }
}
