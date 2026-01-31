package com.example.petscheduler;

import javax.persistence.*;

@Entity
public class Pet {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @ManyToOne
    private Customer owner;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }
}
