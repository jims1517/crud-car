package com.ordono.webdev;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DbTester implements CommandLineRunner {

    private final CarRepository carRepository;

    public DbTester(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // carRepository.save(new Car()); ← remove or comment this out

        carRepository.findAll().forEach(carRow -> {
            System.out.println(
                    carRow.getMake() + " " +
                            carRow.getModel() + " " +
                            carRow.getColor() + " " +
                            carRow.getBodyType() + " " +
                            carRow.getEngineType() + " " +
                            carRow.getLicensePlate()
            );
        });
    }

}
