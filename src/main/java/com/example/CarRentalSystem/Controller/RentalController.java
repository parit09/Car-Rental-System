package com.example.CarRentalSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.CarRentalSystem.Models.Rental;
import com.example.CarRentalSystem.Models.RentalForm;
import com.example.CarRentalSystem.Services.CarService;
import com.example.CarRentalSystem.Services.RentalService;
import com.example.CarRentalSystem.Services.UserService;

@Controller
@RequestMapping("/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;

    @Autowired
    private CarService carService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listRentals(Model model) {
        try {
            model.addAttribute("rentals", rentalService.getAllRentals());
            List<Rental> rentals = rentalService.getAllRentals();
        } catch (Exception e) {
            System.out.println("Error loading rentals: " + e.getMessage());
        }
        return "rentalList";
    }

    @GetMapping("/rentalList")
    public String showRentalList(Model model) {
        List<Rental> rentals = rentalService.getAllRentals();
        System.out.println("Rentals: " + rentals);
        model.addAttribute("rentals", rentals);
        return "rentalList";
    }

    @GetMapping("/new")
    public String showRentalForm(Model model) {
        model.addAttribute("rentalForm", new RentalForm());
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("cars", carService.getAllCars());
        return "rentalForm";
    }

    @GetMapping("/delete/{id}")
    public String deleteRental(@PathVariable Long id) {
        rentalService.deleteRental(id);
        return "redirect:/rentals";
    }

    @GetMapping("/{id}")
    public String viewRentalDetails(@PathVariable Long id, Model model) {
        Rental rental = rentalService.getRentalById(id);
        if (rental != null) {
            model.addAttribute("rental", rental);
            model.addAttribute("car", rental.getCar());
            model.addAttribute("user", rental.getUser());
        }
        return "rentalDetails";
    }

    @PostMapping("/save")
    public String saveRental(@ModelAttribute RentalForm rentalForm, Model model) {
        Rental rental = new Rental();
        rental.setUser(rentalForm.getUserId() != null ? userService.getUserById(rentalForm.getUserId()) : null);
        rental.setCar(rentalForm.getCarId() != null ? carService.getCarById(rentalForm.getCarId()) : null);
        rental.setStartDate(rentalForm.getStartDate());
        rental.setEndDate(rentalForm.getEndDate());

        if (rental.getUser() == null || rental.getCar() == null) {
            model.addAttribute("error", "Invalid user or car selected. Please select both.");
            model.addAttribute("rentalForm", rentalForm);
            model.addAttribute("users", userService.getAllUsers());
            model.addAttribute("cars", carService.getAllCars());
            return "rentalForm";
        }

        rentalService.saveRental(rental);
        return "redirect:/rentals";
    }
    
}