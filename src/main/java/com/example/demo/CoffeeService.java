package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoffeeService {

    private final CoffeeRepository coffeeRepository;

    @Autowired
    public CoffeeService(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    public List<Coffee> getAll() {
        return coffeeRepository.findAll();
    }

    public Coffee getById(Long id) {
        Optional<Coffee> optionalCoffee = coffeeRepository.findById(id);
        return optionalCoffee.orElse(null);
    }

    public Coffee add(Coffee coffee) {
        // ID should be null for new entities, let DB auto-generate
        coffee.setId(null);
        return coffeeRepository.save(coffee);
    }

    public Coffee update(Long id, Coffee newCoffee) {
        Optional<Coffee> optionalCoffee = coffeeRepository.findById(id);
        if (optionalCoffee.isPresent()) {
            Coffee existingCoffee = optionalCoffee.get();
            existingCoffee.setName(newCoffee.getName());
            existingCoffee.setPrice(newCoffee.getPrice());
            return coffeeRepository.save(existingCoffee);
        }
        return null;
    }

    public boolean delete(Long id) {
        if (coffeeRepository.existsById(id)) {
            coffeeRepository.deleteById(id);
            return true;
        }
        return false;
    }

}