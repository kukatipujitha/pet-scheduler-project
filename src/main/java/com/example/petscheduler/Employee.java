package com.example.petscheduler;

import com.example.petscheduler.enums.EmployeeSkill;

import javax.persistence.*;
import java.util.Set;

@Entity
public class Employee {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<EmployeeSkill> skills;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }
}
