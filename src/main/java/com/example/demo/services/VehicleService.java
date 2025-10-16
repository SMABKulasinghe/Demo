package com.example.demo.services;

import com.example.demo.dtos.VehicleDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface VehicleService {
    ResponseEntity<VehicleDto> addVehicle(VehicleDto vehicleDto);

    ResponseEntity<VehicleDto> updateVehicle(Long vehicleId, VehicleDto vehicleDto);

    ResponseEntity<VehicleDto> deleteVehicle(Long vehicleId);

    ResponseEntity<List<VehicleDto>> getAllVehicleDetails();

    ResponseEntity<List<VehicleDto>> getAllVehicleDetailsTable();
}
