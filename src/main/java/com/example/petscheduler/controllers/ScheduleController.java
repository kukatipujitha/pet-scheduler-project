package com.example.petscheduler.controller;

import com.example.petscheduler.Schedule;
import com.example.petscheduler.enums.EmployeeSkill;
import com.example.petscheduler.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public Schedule createSchedule(@RequestBody Schedule schedule,
                                   @RequestParam List<Long> employeeIds,
                                   @RequestParam List<Long> petIds) {
        return scheduleService.saveSchedule(schedule, employeeIds, petIds);
    }

    @GetMapping("/pet/{petId}")
    public List<Schedule> getSchedulesForPet(@PathVariable Long petId) {
        return scheduleService.getSchedulesForPet(petId);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Schedule> getSchedulesForEmployee(@PathVariable Long employeeId) {
        return scheduleService.getSchedulesForEmployee(employeeId);
    }

    @GetMapping("/availability")
    public List<?> findEmployeesForService(@RequestParam EmployeeSkill skill,
                                           @RequestParam String date) {
        return scheduleService.findEmployeesForService(skill, LocalDate.parse(date));
    }
}
