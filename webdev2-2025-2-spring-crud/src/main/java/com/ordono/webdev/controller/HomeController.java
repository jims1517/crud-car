package com.ordono.webdev.controller;

import com.ordono.webdev.model.Car;
import com.ordono.webdev.repository.CarRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
public class HomeController {
    private final CarRepository carRepository;
    public HomeController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Car> cars = carRepository.findAll();
        model.addAttribute("cars", cars);
        return "index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        Car car = new Car();
        model.addAttribute("car", car);
        return "create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Car car) {
        carRepository.save(car);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editCar(@PathVariable("id") int id, Model model) {
        Optional<Car> carOpt = carRepository.findById(id);
        if (carOpt.isPresent()) {
            model.addAttribute("car", carOpt.get());
            return "edit";
        }
        return "redirect:/";
    }

    @PostMapping("/update/{id}")
    public String updateCar(@PathVariable("id") int id, @ModelAttribute Car car) {
        car.setId(id);
        carRepository.save(car);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteCar(@PathVariable("id") int id) {
        carRepository.deleteById(id);
        return "redirect:/";
    }
}
