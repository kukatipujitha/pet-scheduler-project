package com.example.petscheduler.repository;

import com.example.petscheduler.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}