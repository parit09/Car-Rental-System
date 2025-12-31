package com.example.CarRentalSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CarRentalSystem.Models.Car;

public interface CarRepository extends JpaRepository<Car, Long> {
}