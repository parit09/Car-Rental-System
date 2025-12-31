package com.example.CarRentalSystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.CarRentalSystem.Models.Car;
import com.example.CarRentalSystem.Models.User;
import com.example.CarRentalSystem.Repository.CarRepository;
import com.example.CarRentalSystem.Repository.UserRepository;

@SpringBootApplication
public class CarRentalSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarRentalSystemApplication.class, args);
    }

    @Bean
    public CommandLineRunner dataLoader(UserRepository userRepo, CarRepository carRepo) {
        return args -> {
            userRepo.save(new User("John Doe", "john@example.com", "password123", "USER"));
            userRepo.save(new User("Jane Smith", "jane@example.com", "password456", "ADMIN"));

            // Save cars
            carRepo.save(new Car("Toyota", "Corolla", 40.0));
            carRepo.save(new Car("Honda", "Civic", 45.0));
            carRepo.save(new Car("Ford", "Mustang", 70.0));
        };
    }
}