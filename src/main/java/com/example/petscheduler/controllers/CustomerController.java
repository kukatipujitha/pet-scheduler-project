package com.example.petscheduler.controller;

import com.example.petscheduler.Customer;
import com.example.petscheduler.Pet;
import com.example.petscheduler.service.CustomerService;
import com.example.petscheduler.service.PetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;
    private final PetService petService;

    public CustomerController(CustomerService customerService, PetService petService) {
        this.customerService = customerService;
        this.petService = petService;
    }

    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/pet/{petId}")
    public Customer getOwnerByPet(@PathVariable Long petId) {
        return customerService.getCustomerByPet(petId);
    }

    @PostMapping("/{customerId}/pet")
    public Pet addPetToCustomer(@PathVariable Long customerId, @RequestBody Pet pet) {
        return petService.savePet(pet, customerId);
    }

    @GetMapping("/{customerId}/pet")
    public List<Pet> getPetsByOwner(@PathVariable Long customerId) {
        return petService.getPetsByOwner(customerId);
    }
}
