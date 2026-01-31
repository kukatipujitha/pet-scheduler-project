package com.example.petscheduler.repository;

import com.example.petscheduler.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}