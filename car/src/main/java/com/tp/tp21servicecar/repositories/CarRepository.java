package com.tp.tp21servicecar.repositories;

import com.tp.tp21servicecar.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repository interface for Car entity persistence operations
public interface CarRepository extends JpaRepository<Car, Long> {

    List<Car> findByClientId(Long clientId);
}