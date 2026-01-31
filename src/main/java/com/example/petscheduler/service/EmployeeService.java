package com.example.petscheduler.service;

import com.example.petscheduler.Employee;
import com.example.petscheduler.enums.EmployeeSkill;
import com.example.petscheduler.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }


    public void setAvailability(Long employeeId, Set<EmployeeSkill> skills) {
        Employee employee = findById(employeeId);
        if (employee != null) {
            employee.setSkills(skills); // Set<EmployeeSkill>
            employeeRepository.save(employee);
        }
    }
}
