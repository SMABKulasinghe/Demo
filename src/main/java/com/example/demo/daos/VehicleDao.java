package com.example.demo.daos;

import com.example.demo.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface VehicleDao extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findAllByVehicleStatus(boolean b);
}
