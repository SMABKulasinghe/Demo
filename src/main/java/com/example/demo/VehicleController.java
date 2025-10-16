package com.example.demo;


import com.example.demo.dtos.VehicleDto;
import com.example.demo.models.Vehicle;
import com.example.demo.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value="vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping(value="/add")
    public ResponseEntity<VehicleDto> addVehicle(@RequestBody VehicleDto vehicleDto){
        return vehicleService.addVehicle(vehicleDto);
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @PutMapping(value="/update/{vehicleId}")
    public ResponseEntity<VehicleDto> updateVehicle(@PathVariable Long vehicleId,@RequestBody VehicleDto vehicleDto){
        return vehicleService.updateVehicle(vehicleId,vehicleDto);
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @PutMapping(value="/delete/{vehicleId}")
    public ResponseEntity<VehicleDto> deleteVehicle(@PathVariable Long vehicleId){
        return vehicleService.deleteVehicle(vehicleId);
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping(value="/get-all-for-dropdown")
    public  ResponseEntity<List<VehicleDto>> getAllVehicleDetails(){
        return vehicleService.getAllVehicleDetails();
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping(value="/get-all-for-table")
    public  ResponseEntity<List<VehicleDto>> getAllVehicleDetailsTable(){
        return vehicleService.getAllVehicleDetailsTable();
    }

}
