package com.example.petscheduler.service;

import com.example.petscheduler.Customer;
import com.example.petscheduler.Pet;
import com.example.petscheduler.repository.CustomerRepository;
import com.example.petscheduler.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PetRepository petRepository;

    public CustomerService(CustomerRepository customerRepository, PetRepository petRepository) {
        this.customerRepository = customerRepository;
        this.petRepository = petRepository;
    }

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerByPet(Long petId) {
        return petRepository.findById(petId)
                .map(Pet::getOwner)
                .orElse(null);
    }
}
