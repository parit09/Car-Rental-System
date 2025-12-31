package com.example.CarRentalSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CarRentalSystem.Models.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}