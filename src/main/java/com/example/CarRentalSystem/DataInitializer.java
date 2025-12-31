package com.example.CarRentalSystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.CarRentalSystem.Models.Car;
import com.example.CarRentalSystem.Models.User;
import com.example.CarRentalSystem.Services.CarService;
import com.example.CarRentalSystem.Services.UserService;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final CarService carService;

    public DataInitializer(UserService userService, CarService carService) {
        this.userService = userService;
        this.carService = carService;
    }

    @Override
    public void run(String... args) throws Exception {
        userService.saveUser(new User("John Doe", "john@example.com", "password123", "USER"));
        userService.saveUser(new User("Jane Smith", "jane@example.com", "password456", "ADMIN"));

        carService.saveCar(new Car("Toyota", "Camry"));
        carService.saveCar(new Car("Honda", "Civic"));
    }
}