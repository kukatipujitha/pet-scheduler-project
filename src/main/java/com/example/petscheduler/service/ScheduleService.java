package com.example.petscheduler.service;

import com.example.petscheduler.Employee;
import com.example.petscheduler.Pet;
import com.example.petscheduler.Schedule;
import com.example.petscheduler.enums.EmployeeSkill;
import com.example.petscheduler.repository.EmployeeRepository;
import com.example.petscheduler.repository.PetRepository;
import com.example.petscheduler.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           EmployeeRepository employeeRepository,
                           PetRepository petRepository) {
        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
    }

    public Schedule saveSchedule(Schedule schedule,
                                 List<Long> employeeIds,
                                 List<Long> petIds) {

        schedule.setEmployees(
                employeeRepository.findAllById(employeeIds)
        );
        schedule.setPets(
                petRepository.findAllById(petIds)
        );
        return scheduleRepository.save(schedule);
    }

    public List<Employee> findEmployeesForService(EmployeeSkill skill, LocalDate date) {
        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getSkills().contains(skill))
                .collect(Collectors.toList());
    }

    public List<Schedule> getSchedulesForPet(Long petId) {
        return scheduleRepository.findAll()
                .stream()
                .filter(s -> s.getPets().stream().anyMatch(p -> p.getId().equals(petId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getSchedulesForEmployee(Long employeeId) {
        return scheduleRepository.findAll()
                .stream()
                .filter(s -> s.getEmployees().stream().anyMatch(e -> e.getId().equals(employeeId)))
                .collect(Collectors.toList());
    }
}
