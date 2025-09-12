package com.ordono.webdev.repository;

import com.ordono.webdev.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Integer> {
}
