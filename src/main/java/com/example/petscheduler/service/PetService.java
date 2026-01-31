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
public class PetService {

    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet savePet(Pet pet, Long ownerId) {
        Customer owner = customerRepository.findById(ownerId).orElse(null);
        pet.setOwner(owner);
        return petRepository.save(pet);
    }

    public List<Pet> getPetsByOwner(Long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }
}
