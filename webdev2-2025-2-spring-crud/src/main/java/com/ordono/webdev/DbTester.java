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
        // Sample data with new fields
        Car car = new Car();
        car.setMake("Toyota");
        car.setModel("Vios");
        car.setYear(2017);
        car.setColor("Grey");
        car.setBodyType("Sedan");
        car.setEngineType("1.5L I4");
        car.setLicensePlate("ABC-1234");

        carRepository.save(car);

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
