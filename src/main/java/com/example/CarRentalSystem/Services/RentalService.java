package com.example.CarRentalSystem.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CarRentalSystem.Models.Rental;
import com.example.CarRentalSystem.Repository.RentalRepository;

@Service
public class RentalService {

    @Autowired
    private RentalRepository rentalRepository;

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public Rental getRentalById(Long id) {
        return rentalRepository.findById(id).orElse(null);
    }

    public void deleteRental(Long id) {
        rentalRepository.deleteById(id);
    }
    
    public Rental saveRental(Rental rental) {
        if (rental.getUser() == null || rental.getCar() == null) {
            System.out.println("Error: User or Car is null. Rental not saved.");
            return null;
        }
        Rental savedRental = rentalRepository.save(rental);
        System.out.println("Rental saved: " + savedRental);
        return savedRental;
    }
}