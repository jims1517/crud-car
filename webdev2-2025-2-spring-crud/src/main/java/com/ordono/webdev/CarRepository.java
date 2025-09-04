    package com.ordono.webdev;

    import org.springframework.data.jpa.repository.JpaRepository;

    public interface CarRepository extends JpaRepository<Car, Integer> {
    }
