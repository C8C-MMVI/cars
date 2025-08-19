package com.lui.cars.controller;

import com.lui.cars.model.Car;
import com.lui.cars.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CarController {

    private final CarService carService;

    // Constructor injection of the service
    public CarController(CarService carService) {
        this.carService = carService;
    }

    // Display list of cars
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cars", carService.getAllCars());
        return "index";  // Thymeleaf view showing all cars
    }

    // Show form to add a new car
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("car", new Car());
        return "add";  // Thymeleaf form for adding a car
    }

    // Handle form submission for adding new car
    @PostMapping("/add")
    public String addCar(@ModelAttribute Car car) {
        carService.addCar(car);
        return "redirect:/";
    }

    // Show form to edit existing car
    @GetMapping("/edit")
    public String showEditForm(@RequestParam int id, Model model) {
        Car car = carService.getCar(id);
        if (car == null) {
            model.addAttribute("error", "Car not found");
            return "error";  // You can create an error.html for this
        }
        model.addAttribute("car", car);
        return "edit";  // Thymeleaf form for editing car
    }

    // Handle form submission for updating car
    @PostMapping("/update")
    public String updateCar(@ModelAttribute Car car) {
        carService.updateCar(car.getCarID(), car);
        return "redirect:/";
    }

    // Delete car by id
    @GetMapping("/delete")
    public String deleteCar(@RequestParam int id) {
        carService.deleteCar(id);
        return "redirect:/";
    }
}
